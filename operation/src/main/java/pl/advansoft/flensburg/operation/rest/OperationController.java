package pl.advansoft.flensburg.operation.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.flensburg.common.model.OperationStatus;
import pl.advansoft.flensburg.common.model.OutboxStatus;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.model.OperationOutbox;
import pl.advansoft.flensburg.operation.model.Outbox;
import pl.advansoft.flensburg.operation.repository.OperationOutboxRepository;
import pl.advansoft.flensburg.operation.repository.OperationRepository;
import pl.advansoft.flensburg.operation.repository.OutboxRepository;
import tools.jackson.databind.node.NullNode;

import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/operations")
public class OperationController {

    public static final int OPERATION_MESSAGE_TYPE = 1;

    private final OperationRepository operationRepository;
    private final OperationOutboxRepository operationOutboxRepository;
    private final OutboxRepository outboxRepository;

    public OperationController(OperationRepository operationRepository,
                               OperationOutboxRepository operationOutboxRepository,
                               OutboxRepository outboxRepository) {
        this.operationRepository = operationRepository;
        this.operationOutboxRepository = operationOutboxRepository;
        this.outboxRepository = outboxRepository;
    }

    @Transactional
    @PostMapping
    public ResponseEntity<Operation> createOperation(@RequestBody Operation operation) {
        operation.setStatus(OperationStatus.PENDING);
        Operation result = operationRepository.save(operation);

        OperationOutbox operationOutbox = new OperationOutbox();
        operationOutbox.setId(result.getId());
        operationOutbox.setCustomerId(result.getCustomerId());
        operationOutbox.setAmount(result.getAmount());
        operationOutbox.setStatus(result.getStatus());
        operationOutbox.setOutboxStatus(OutboxStatus.STARTED);
        operationOutboxRepository.save(operationOutbox);

        Outbox outbox = new Outbox();
        outbox.setId(result.getId());
        outbox.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        outbox.setProcessed(false);
        outbox.setMessageType(OPERATION_MESSAGE_TYPE);
//      outbox.setCustomerId(result.getCustomerId());
//      outbox.setAmount(result.getAmount());
//      outbox.setStatus(result.getStatus());
        outbox.setMessageData(NullNode.getInstance());
        outboxRepository.save(outbox);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Operation> getOperation(@PathVariable UUID id) {
        Optional<Operation> optional = operationRepository.findById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
