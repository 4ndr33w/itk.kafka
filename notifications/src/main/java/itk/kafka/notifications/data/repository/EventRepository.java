package itk.kafka.notifications.data.repository;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface EventRepository extends JpaRepository<ProcessedEvent, UUID> {
	boolean existsByOrderId(UUID orderId);
	List<ProcessedEvent> findAllByOrderStatus(OrderStatus orderStatus);
}