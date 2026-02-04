package itk.kafka.orders.data.event;

import itk.kafka.orders.data.enums.OrderStatus;
import itk.kafka.orders.data.event.abstraction.BaseEvent;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderCreatedEvent implements BaseEvent {
	private UUID messageId;
	private UUID orderId;
	private UUID customerId;
	private List<UUID> productIds;
	private ZonedDateTime orderDate;
	private String shippingAddress;
	private OrderStatus orderStatus;
	private int retryCount;
}