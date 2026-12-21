package pl.advansoft.flensburg.operation.scheduler;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.operation.mapper.OutboxMapper;
import pl.advansoft.flensburg.operation.model.Outbox;
import pl.advansoft.flensburg.operation.repository.OutboxRepository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class OperationCreatedOutboxScheduler {

    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, OperationKafka> kafkaTemplate;
    private final OutboxMapper outboxMapper;

    public OperationCreatedOutboxScheduler(OutboxRepository outboxRepository,
                                           KafkaTemplate<String, OperationKafka> kafkaTemplate,
                                           OutboxMapper outboxMapper) {
        this.outboxRepository = outboxRepository;
        this.kafkaTemplate = kafkaTemplate;
        this.outboxMapper = outboxMapper;
    }

    @Transactional
    @Scheduled(initialDelayString = "20000", fixedDelayString = "15000")
    public void processOutboxMessage() {
        List<Outbox> notProcessed = outboxRepository.findAllByProcessed(false);

        notProcessed.forEach(element -> {
            OperationKafka kafka = outboxMapper.toOperationKafka(element);
            CompletableFuture<SendResult<String, OperationKafka>> operation = kafkaTemplate.send("operation", kafka);
            operation.whenComplete((result, ex) -> {
                element.setProcessed(ex == null);
                outboxRepository.save(element);
            });
        });
    }
}
