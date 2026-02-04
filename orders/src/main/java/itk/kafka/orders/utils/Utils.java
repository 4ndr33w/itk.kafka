package itk.kafka.orders.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.event.OrderCreatedEvent;
import itk.kafka.orders.data.event.abstraction.BaseEvent;
import itk.kafka.orders.exception.EventProcessingException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Component
@RequiredArgsConstructor
public class Utils {
	
	private final ObjectMapper objectMapper;
	
	public BaseEvent getEventPayload(Outbox outbox) {
		try {
			String payload = outbox.getPayload().toString();
			OrderCreatedEvent event = objectMapper.readValue(payload, OrderCreatedEvent.class);
			event.setMessageId(outbox.getId());
			return event;
		} catch(JsonProcessingException e) {
			throw new EventProcessingException(e.getMessage());
		}
	}
}