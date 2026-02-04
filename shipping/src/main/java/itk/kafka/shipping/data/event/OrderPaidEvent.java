package itk.kafka.shipping.data.event;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import itk.kafka.shipping.data.enums.OrderStatus;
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
public class OrderPaidEvent {
	private String type;
	private UUID messageId;
	private UUID orderId;
	private UUID customerId;
	private List<UUID> productIds;
	private ZonedDateTime orderDate;
	private String shippingAddress;
	private OrderStatus orderStatus;
	private Integer retryCount;
	private ZonedDateTime paymentDate;
	private UUID paymentId;
	
	@Override
	public String toString() {
		return "OrderPaidEvent{" +
				"type='" + type + '\'' +
				", messageId=" + messageId +
				", orderId=" + orderId +
				", customerId=" + customerId +
				", productIds=" + productIds +
				", orderDate=" + orderDate +
				", shippingAddress='" + shippingAddress + '\'' +
				", orderStatus=" + orderStatus +
				", retryCount=" + retryCount +
				", paymentDate=" + paymentDate +
				", paymentId=" + paymentId +
				'}';
	}
}