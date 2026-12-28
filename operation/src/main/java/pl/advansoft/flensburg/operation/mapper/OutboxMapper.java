package pl.advansoft.flensburg.operation.mapper;

import org.springframework.stereotype.Component;
import pl.advansoft.flensburg.common.model.OperationKafka;
import pl.advansoft.flensburg.operation.model.JsonOperation;
import pl.advansoft.flensburg.operation.model.Operation;
import pl.advansoft.flensburg.operation.model.Outbox;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.sql.Timestamp;

@Component
public class OutboxMapper {

    public static final int OPERATION_MESSAGE_TYPE = 1;

    private final JsonMapper jsonMapper;

    public OutboxMapper(JsonMapper jsonMapper) {
        this.jsonMapper = jsonMapper;
    }

    public Outbox from(Operation operation) {

        Outbox outbox = new Outbox();

        outbox.setId(operation.getId());
        outbox.setCreatedDate(new Timestamp(System.currentTimeMillis()));
        outbox.setProcessed(false);
        outbox.setMessageType(OPERATION_MESSAGE_TYPE);

        JsonOperation jsonOperation = new JsonOperation(
                operation.getCustomerId(),
                operation.getAmount(),
                operation.getStatus()
        );

        outbox.setMessageData(jsonMapper.convertValue(jsonOperation, JsonNode.class));

        return outbox;
    }

    public OperationKafka toOperationKafka(Outbox outbox) {

        OperationKafka kafka = new OperationKafka();

        kafka.setId(outbox.getId());

        JsonNode data = outbox.getMessageData();
        JsonOperation jsonOperation = jsonMapper.convertValue(data, JsonOperation.class);

        kafka.setCustomerId(jsonOperation.customerId());
        kafka.setAmount(jsonOperation.amount());
        kafka.setStatus(jsonOperation.status());

        return kafka;
    }
}
