package pl.advansoft.flensburg.customer.listener;


import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import pl.advansoft.flensburg.common.model.OperationKafka;

@Component
public class Listener {

    @KafkaListener(topics = "operations", groupId = "foo")
    public void listenGroupFoo(OperationKafka message) {
        System.out.println("Received Message in group foo: " + message);
    }
}
