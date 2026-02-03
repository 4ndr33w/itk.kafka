package itk.kafka.payment.data.event.abstraction;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import itk.kafka.payment.data.enums.OrderStatus;
import itk.kafka.payment.data.event.OrderCreatedEvent;
import itk.kafka.payment.data.event.OrderPaidEvent;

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
		@JsonSubTypes.Type(value = OrderCreatedEvent.class, name = "OrderCreatedEvent"),
		@JsonSubTypes.Type(value = OrderPaidEvent.class, name = "OrderPaidEvent")
})
public interface Event {
	UUID getMessageId();
	UUID getOrderId();
	UUID getCustomerId();
	OrderStatus getOrderStatus();
}