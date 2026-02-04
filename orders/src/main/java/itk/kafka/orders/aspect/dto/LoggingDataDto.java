package itk.kafka.orders.aspect.dto;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record LoggingDataDto(
		String className,
		String methodName,
		Object[] args,
		long startTime
) {
}
