package pl.advansoft.flensburg.operation.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.repository.OperationRepository;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/operations")
public class OperationController {

    OperationRepository operationRepository;

    public OperationController(OperationRepository operationRepository) {
        this.operationRepository = operationRepository;
    }

    @PostMapping
    public ResponseEntity<Operation> createOperation(@RequestBody Operation operation) {
        return ResponseEntity.ok(operationRepository.save(operation));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Operation> getOperation(@PathVariable UUID id) {
        Optional<Operation> optional = operationRepository.findById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
}
