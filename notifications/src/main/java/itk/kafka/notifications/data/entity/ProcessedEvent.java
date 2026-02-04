package itk.kafka.notifications.data.entity;

import itk.kafka.notifications.data.enums.OrderStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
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
@Entity
@Table(name = "processed_events")
@NoArgsConstructor
@AllArgsConstructor
public class ProcessedEvent {
	
	@Id
	private UUID orderId;
	private UUID customerId;
	private ZonedDateTime shippedDate;
	@Enumerated(EnumType.STRING)
	private OrderStatus orderStatus;
	private UUID shipmentId;
	private String shippingAddress;
	@Column(updatable = false)
	private ZonedDateTime processedAt;
	
	@PrePersist
	private void onCreate() {
		this.processedAt = ZonedDateTime.now();
	}
}