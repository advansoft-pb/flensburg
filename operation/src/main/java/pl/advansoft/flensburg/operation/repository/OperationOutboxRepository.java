package pl.advansoft.flensburg.operation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.advansoft.flensburg.common.model.OutboxStatus;
import pl.advansoft.flensburg.operation.model.OperationOutbox;

import java.util.List;
import java.util.UUID;

public interface OperationOutboxRepository extends JpaRepository<OperationOutbox, UUID> {
    List<OperationOutbox> findAllByOutboxStatus(OutboxStatus outboxStatus);
}
