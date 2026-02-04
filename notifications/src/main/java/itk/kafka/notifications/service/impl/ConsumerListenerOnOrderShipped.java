package itk.kafka.notifications.service.impl;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.event.OrderShippedEvent;
import itk.kafka.notifications.service.ConsumerListener;
import itk.kafka.notifications.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ConsumerListenerOnOrderShipped implements ConsumerListener<OrderShippedEvent> {
	
	private final EventService eventService;
	
	@Override
	@KafkaHandler
	@KafkaListener(topics = "${kafka.topics.orderShippedTopic}")
	public void consume(OrderShippedEvent event) {
		ProcessedEvent processedEvent = eventService.saveEvent(event);
	}
}