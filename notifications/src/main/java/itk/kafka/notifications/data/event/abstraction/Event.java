package itk.kafka.notifications.data.event.abstraction;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import itk.kafka.notifications.data.enums.OrderStatus;
import itk.kafka.notifications.data.event.OrderShippedEvent;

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
		@JsonSubTypes.Type(value = OrderShippedEvent.class, name = "OrderShippedEvent"),
		@JsonSubTypes.Type(value = OrderShippedEvent.class, name = "OrderNotificationEvent")
})
public interface Event {
	UUID getOrderId();
	UUID getCustomerId();
	OrderStatus getOrderStatus();
}