package itk.kafka.notifications.service;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.enums.OrderStatus;
import itk.kafka.notifications.data.event.OrderShippedEvent;

import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface EventService {
	
	ProcessedEvent saveEvent(OrderShippedEvent event);
	Set<UUID> sendEvent(List<ProcessedEvent> events);
	List<ProcessedEvent> findEventsByStatus(OrderStatus status);
	void saveEvents(List<ProcessedEvent> events);
}