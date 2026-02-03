package itk.kafka.orders.data.event.abstraction;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import itk.kafka.orders.data.event.OrderCreatedEvent;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@JsonTypeInfo(
		use = JsonTypeInfo.Id.NAME,
		include = JsonTypeInfo.As.PROPERTY,
		property = "type"
)
@JsonSubTypes({
		@JsonSubTypes.Type(value = OrderCreatedEvent.class, name = "OrderCreatedEvent")
})
public interface BaseEvent {
	UUID getOrderId();
	UUID getMessageId();
	UUID getCustomerId();
}