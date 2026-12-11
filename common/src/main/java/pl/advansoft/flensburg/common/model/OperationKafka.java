package pl.advansoft.flensburg.common.model;

import java.math.BigDecimal;
import java.util.UUID;

public class OperationKafka {
    private UUID customerId;
    private BigDecimal amount;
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