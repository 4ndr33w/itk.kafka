package itk.kafka.orders.data.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Getter
@RequiredArgsConstructor
public enum EventStatus {
	
	CREATED("CREATED"),
	SENT("SENT");
	
	private final String value;
}