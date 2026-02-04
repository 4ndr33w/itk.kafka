package itk.kafka.orders.data.dto.request;

import java.math.BigDecimal;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record ProductRequestDto(
		String name,
		String description,
		BigDecimal price,
		Long quantityInStock
) {
}