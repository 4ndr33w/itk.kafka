package itk.kafka.orders.service;

import itk.kafka.orders.data.entity.Outbox;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface EventService {
	
	void sendEvent(Outbox outboxEvent);
}