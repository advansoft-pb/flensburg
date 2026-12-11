package pl.advansoft.flensburg;

import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

public class ModelJacksonJsonDeserializer<T> extends JacksonJsonDeserializer<T> {
    public ModelJacksonJsonDeserializer() {
        addTrustedPackages("pl.advansoft.flensburg.common.model");
    }
}
