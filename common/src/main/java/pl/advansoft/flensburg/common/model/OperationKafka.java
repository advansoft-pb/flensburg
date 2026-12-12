package pl.advansoft.flensburg.common.model;

import java.math.BigDecimal;
import java.util.UUID;

public class OperationKafka {
    private UUID id;
    private UUID customerId;
    private BigDecimal amount;
    private OperationStatus status;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "OperationKafka{id=" + id
                + ", customerId=" + customerId
                + ", amount=" + amount
                + ", status=" + status + '}';
    }
}