package itk.kafka.shipping.data.event.abstraction;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import itk.kafka.shipping.data.enums.OrderStatus;
import itk.kafka.shipping.data.event.OrderPaidEvent;
import itk.kafka.shipping.data.event.OrderShippedEvent;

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
		@JsonSubTypes.Type(value = OrderPaidEvent.class, name = "OrderPaidEvent")
})
public interface Event {
	UUID getMessageId();
	UUID getOrderId();
	UUID getCustomerId();
	OrderStatus getOrderStatus();
}