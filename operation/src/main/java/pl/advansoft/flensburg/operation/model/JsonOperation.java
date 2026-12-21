package pl.advansoft.flensburg.operation.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import pl.advansoft.flensburg.common.model.OperationStatus;

import java.math.BigDecimal;
import java.util.UUID;

public record JsonOperation(
        @JsonProperty UUID customerId,
        @JsonProperty BigDecimal amount,
        @JsonProperty OperationStatus status) {
}
