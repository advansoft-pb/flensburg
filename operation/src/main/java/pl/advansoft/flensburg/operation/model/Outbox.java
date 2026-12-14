package pl.advansoft.flensburg.operation.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import tools.jackson.databind.JsonNode;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
public class Outbox {

    @Id
    @Column(unique = true)
    private UUID id;

    @Column(nullable = false)
    private Timestamp createdDate;

    @Column(nullable = false)
    private boolean processed;

    @Column(nullable = false)
    private int messageType;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable = false)
    private JsonNode messageData;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    public boolean isProcessed() {
        return processed;
    }

    public void setProcessed(boolean processed) {
        this.processed = processed;
    }

    public int getMessageType() {
        return messageType;
    }

    public void setMessageType(int messageType) {
        this.messageType = messageType;
    }

    public JsonNode getMessageData() {
        return messageData;
    }

    public void setMessageData(JsonNode messageData) {
        this.messageData = messageData;
    }
}
