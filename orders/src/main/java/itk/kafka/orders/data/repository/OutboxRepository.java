package itk.kafka.orders.data.repository;

import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.enums.EventStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface OutboxRepository extends JpaRepository<Outbox, UUID> {
	
	List<Outbox> findAllByStatus(EventStatus status);
}