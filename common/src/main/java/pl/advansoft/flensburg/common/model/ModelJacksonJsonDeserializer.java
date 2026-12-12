package pl.advansoft.flensburg.common.model;

import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

public class ModelJacksonJsonDeserializer<T> extends JacksonJsonDeserializer<T> {
    public ModelJacksonJsonDeserializer() {
        addTrustedPackages("pl.advansoft.flensburg.common.model");
    }
}
