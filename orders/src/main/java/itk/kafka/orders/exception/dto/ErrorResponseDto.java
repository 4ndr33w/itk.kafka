package itk.kafka.orders.exception.dto;

import java.time.ZonedDateTime;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record ErrorResponseDto(
		Integer httpStatus,
		String message,
		ZonedDateTime timestamp
) {
}