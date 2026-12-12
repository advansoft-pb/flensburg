package pl.advansoft.flensburg.customer.listener;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.common.model.OperationStatus;
import pl.advansoft.flensburg.customer.model.Customer;
import pl.advansoft.flensburg.customer.repository.CustomerRepository;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.logging.Logger;

@Component
public class Listener {

    private static final Logger log = Logger.getLogger(Listener.class.getName());

    private final CustomerRepository customerRepository;
    private final KafkaTemplate<String, OperationKafka> kafkaTemplate;

    public Listener(CustomerRepository customerRepository, KafkaTemplate<String, OperationKafka> kafkaTemplate) {
        this.customerRepository = customerRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    @KafkaListener(topics = "operation", groupId = "foo")
    public void listenGroupFoo(OperationKafka operationKafka) {

        log.info("operation: operationKafka = " + operationKafka);

        Optional<Customer> optional = customerRepository.findById(operationKafka.getCustomerId());

        if (optional.isEmpty()) {
            operationKafka.setStatus(OperationStatus.CANCELLED);
            kafkaTemplate.send("customer", operationKafka);
            return;
        }

        operationKafka.setStatus(OperationStatus.DONE);

        if (optional.get().getTotal().compareTo(operationKafka.getAmount()) >= 0) {
            optional.get().setTotal(optional.get().getTotal().subtract(operationKafka.getAmount()));
            customerRepository.save(optional.get());
            operationKafka.setAmount(BigDecimal.ZERO);
        }

        kafkaTemplate.send("customer", operationKafka);
    }
}
