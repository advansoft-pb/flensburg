package pl.advansoft.flensburg.operation.listener;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.repository.OperationRepository;

import java.util.Optional;
import java.util.logging.Logger;

@Component
public class Listener {

    private static final Logger log = Logger.getLogger(Listener.class.getName());

    private final OperationRepository operationRepository;

    public Listener(OperationRepository operationRepository) {
        this.operationRepository = operationRepository;
    }

    @Transactional
    @KafkaListener(topics = "customer", groupId = "foo")
    public void listenGroupFoo(OperationKafka operationKafka) {

        log.info("customer: operationKafka = " + operationKafka);

        Optional<Operation> optional = operationRepository.findById(operationKafka.getId());

        if (optional.isEmpty()) {
            return;
        }

        Operation operation = optional.get();
        operation.setStatus(operationKafka.getStatus());
        operation.setAmount(operationKafka.getAmount());

        operationRepository.save(operation);
    }
}
