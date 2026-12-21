package pl.advansoft.flensburg.operation.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.flensburg.common.model.OperationStatus;
import pl.advansoft.flensburg.operation.mapper.OutboxMapper;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.repository.OperationRepository;
import pl.advansoft.flensburg.operation.repository.OutboxRepository;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/operations")
public class OperationController {

    private final OperationRepository operationRepository;
    private final OutboxRepository outboxRepository;
    private final OutboxMapper outboxMapper;

    public OperationController(OperationRepository operationRepository, OutboxRepository outboxRepository, OutboxMapper outboxMapper) {
        this.operationRepository = operationRepository;
        this.outboxRepository = outboxRepository;
        this.outboxMapper = outboxMapper;
    }

    @Transactional
    @PostMapping
    public ResponseEntity<Operation> createOperation(@RequestBody Operation operation) {
        operation.setStatus(OperationStatus.PENDING);
        Operation result = operationRepository.save(operation);
        outboxRepository.save(outboxMapper.from(result));

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Operation> getOperation(@PathVariable UUID id) {
        Optional<Operation> optional = operationRepository.findById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
