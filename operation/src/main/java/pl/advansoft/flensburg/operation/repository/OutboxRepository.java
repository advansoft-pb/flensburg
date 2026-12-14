package pl.advansoft.flensburg.operation.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.advansoft.flensburg.operation.model.Outbox;

import java.util.UUID;

public interface OutboxRepository extends JpaRepository<Outbox, UUID> {
}
