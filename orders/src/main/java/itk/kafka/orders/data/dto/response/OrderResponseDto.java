package itk.kafka.orders.data.dto.response;

import itk.kafka.orders.data.enums.OrderStatus;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record OrderResponseDto(
		UUID id,
		UUID customerId,
		List<UUID> productIds,
		ZonedDateTime orderDate,
		String shippingAddress,
		OrderStatus orderStatus
) {
}