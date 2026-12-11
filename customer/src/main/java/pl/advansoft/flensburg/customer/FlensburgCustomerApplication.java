package pl.advansoft.flensburg.customer;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;
import pl.advansoft.flensburg.ModelJacksonJsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class FlensburgCustomerApplication {

    public static void main(final String... args) {
        SpringApplication.run(FlensburgCustomerApplication.class, args);
    }

    @Bean
    public DefaultKafkaConsumerFactory<?, ?> consumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, JacksonJsonDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, ModelJacksonJsonDeserializer.class);

        return new DefaultKafkaConsumerFactory<>(props);
    }
}
