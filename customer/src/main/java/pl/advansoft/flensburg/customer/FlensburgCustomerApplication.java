package pl.advansoft.flensburg.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import pl.advansoft.flensburg.common.config.ConfigurationKafka;

@SpringBootApplication
@Import(ConfigurationKafka.class)
public class FlensburgCustomerApplication {

    public static void main(final String... args) {
        SpringApplication.run(FlensburgCustomerApplication.class, args);
    }
}
