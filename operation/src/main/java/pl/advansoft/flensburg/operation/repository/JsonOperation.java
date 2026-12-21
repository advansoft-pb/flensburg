package pl.advansoft.flensburg.operation.repository;

import com.fasterxml.jackson.annotation.JsonProperty;
import pl.advansoft.flensburg.common.model.OperationStatus;

import java.math.BigDecimal;
import java.util.UUID;

public class JsonOperation {

    @JsonProperty
    private UUID customerId;

    @JsonProperty
    private BigDecimal amount;

    @JsonProperty
    private OperationStatus status;

    public UUID getCustomerId() {
        return customerId;
    }

    public void setCustomerId(UUID customerId) {
        this.customerId = customerId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public OperationStatus getStatus() {
        return status;
    }

    public void setStatus(OperationStatus status) {
        this.status = status;
    }
}
