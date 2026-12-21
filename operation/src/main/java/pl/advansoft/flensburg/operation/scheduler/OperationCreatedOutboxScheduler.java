package pl.advansoft.flensburg.operation.scheduler;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.common.model.OutboxStatus;
import pl.advansoft.flensburg.operation.model.OperationOutbox;
import pl.advansoft.flensburg.operation.model.Outbox;
import pl.advansoft.flensburg.operation.repository.OperationOutboxRepository;
import pl.advansoft.flensburg.operation.repository.OutboxRepository;
import tools.jackson.databind.JsonNode;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@Component
public class OperationCreatedOutboxScheduler {

    private final OperationOutboxRepository operationOutboxRepository;
    private final OutboxRepository outboxRepository;
    private final KafkaTemplate<String, OperationKafka> kafkaTemplate;

    public OperationCreatedOutboxScheduler(OperationOutboxRepository operationOutboxRepository,
                                           OutboxRepository outboxRepository,
                                           KafkaTemplate<String, OperationKafka> kafkaTemplate) {
        this.operationOutboxRepository = operationOutboxRepository;
        this.outboxRepository = outboxRepository;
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

        List<Outbox> notProcessed = outboxRepository.findAllByProcessed(false);

        notProcessed.forEach(element -> {
            UUID id = element.getId();
            System.out.println("id = " + id);
            JsonNode messageData = element.getMessageData();
            System.out.println("messageData = " + messageData);
        });
    }
}
