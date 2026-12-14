package pl.advansoft.flensburg.operation.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.flensburg.common.model.OperationStatus;
import pl.advansoft.flensburg.common.model.OutboxStatus;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.model.OperationOutbox;
import pl.advansoft.flensburg.operation.repository.OperationOutboxRepository;
import pl.advansoft.flensburg.operation.repository.OperationRepository;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/operations")
public class OperationController {

    private final OperationRepository operationRepository;
    private final OperationOutboxRepository operationOutboxRepository;

    public OperationController(OperationRepository operationRepository,
                               OperationOutboxRepository operationOutboxRepository) {
        this.operationRepository = operationRepository;
        this.operationOutboxRepository = operationOutboxRepository;
    }

    @Transactional
    @PostMapping
    public ResponseEntity<Operation> createOperation(@RequestBody Operation operation) {
        operation.setStatus(OperationStatus.PENDING);
        Operation result = operationRepository.save(operation);

        OperationOutbox outbox = new OperationOutbox();
        outbox.setId(result.getId());
        outbox.setCustomerId(result.getCustomerId());
        outbox.setAmount(result.getAmount());
        outbox.setStatus(result.getStatus());
        outbox.setOutboxStatus(OutboxStatus.STARTED);
        operationOutboxRepository.save(outbox);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Operation> getOperation(@PathVariable UUID id) {
        Optional<Operation> optional = operationRepository.findById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
