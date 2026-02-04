package itk.kafka.notifications.data.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import itk.kafka.notifications.data.enums.OrderStatus;
import itk.kafka.notifications.data.event.abstraction.Event;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class OrderNotificationEvent implements Event {
	private UUID orderId;
	private UUID customerId;
	private ZonedDateTime shippedDate;
	private OrderStatus orderStatus;
	private UUID shipmentId;
	private String shippingAddress;
	private ZonedDateTime processedAt;
}
