package itk.kafka.orders.exception;

public class EventProcessingException extends RuntimeException {
	public EventProcessingException(String message) {
		super(message);
	}
}
