package pl.advansoft.flensburg.operation.scheduler;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.common.model.OutboxStatus;
import pl.advansoft.flensburg.operation.model.OperationOutbox;
import pl.advansoft.flensburg.operation.repository.OperationOutboxRepository;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Component
public class OperationCreatedOutboxScheduler {

    private final OperationOutboxRepository operationOutboxRepository;
    private final KafkaTemplate<String, OperationKafka> kafkaTemplate;

    public OperationCreatedOutboxScheduler(OperationOutboxRepository operationOutboxRepository,
                                           KafkaTemplate<String, OperationKafka> kafkaTemplate) {
        this.operationOutboxRepository = operationOutboxRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    @Scheduled(initialDelayString = "20000", fixedDelayString = "15000")
    public void processOutboxMessage() {

        List<OperationOutbox> started = operationOutboxRepository.findAllByOutboxStatus(OutboxStatus.STARTED);

        started.forEach(element -> {
            OperationKafka kafka = new OperationKafka();
            kafka.setId(element.getId());
            kafka.setCustomerId(element.getCustomerId());
            kafka.setAmount(element.getAmount());
            kafka.setStatus(element.getStatus());
            CompletableFuture<SendResult<String, OperationKafka>> operation = kafkaTemplate.send("operation", kafka);
            operation.whenComplete((result, ex) -> {
                element.setOutboxStatus(ex == null ? OutboxStatus.COMPLETED : OutboxStatus.FAILED);
                operationOutboxRepository.save(element);
            });
        });
    }
}
