package pl.advansoft.flensburg.operation.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.common.model.OperationStatus;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.repository.OperationRepository;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/operations")
public class OperationController {

    private final OperationRepository operationRepository;
    private final KafkaTemplate<String, OperationKafka> kafkaTemplate;

    public OperationController(OperationRepository operationRepository, KafkaTemplate<String, OperationKafka> kafkaTemplate) {
        this.operationRepository = operationRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    @PostMapping
    public ResponseEntity<Operation> createOperation(@RequestBody Operation operation) {
        Operation result = operationRepository.save(operation);
        if (OperationStatus.PENDING == result.getStatus()) {
            OperationKafka kafka = new OperationKafka();
            kafka.setId(result.getId());
            kafka.setCustomerId(result.getCustomerId());
            kafka.setAmount(result.getAmount());
            kafka.setStatus(result.getStatus());
            kafkaTemplate.send("operation", kafka);
        }

        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Operation> getOperation(@PathVariable UUID id) {
        Optional<Operation> optional = operationRepository.findById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
