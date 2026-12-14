package pl.advansoft.flensburg.operation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;
import pl.advansoft.flensburg.common.config.ConfigurationKafka;

@SpringBootApplication
@Import(ConfigurationKafka.class)
@EnableScheduling
public class FlensburgOperationApplication {

    public static void main(final String... args) {
        SpringApplication.run(FlensburgOperationApplication.class, args);
    }
}
