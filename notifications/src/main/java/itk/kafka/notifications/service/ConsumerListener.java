package itk.kafka.notifications.service;

import itk.kafka.notifications.data.event.abstraction.Event;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface ConsumerListener<E extends Event> {
	void consume(E event);
}