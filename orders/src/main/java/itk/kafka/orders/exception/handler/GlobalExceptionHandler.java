package itk.kafka.orders.exception.handler;

import itk.kafka.orders.exception.EventProcessingException;
import itk.kafka.orders.exception.OrderNotFoundException;
import itk.kafka.orders.exception.ProductNotFoundException;
import itk.kafka.orders.exception.dto.ErrorResponseDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.ZonedDateTime;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDto> handleException(Exception e) {
		return buildResponse(e, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(EventProcessingException.class)
	public ResponseEntity<ErrorResponseDto> handleException(EventProcessingException e) {
		return buildResponse(e, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(OrderNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleException(OrderNotFoundException e) {
		return buildResponse(e, HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(ProductNotFoundException.class)
	public ResponseEntity<ErrorResponseDto> handleException(ProductNotFoundException e) {
		return buildResponse(e, HttpStatus.BAD_REQUEST);
	}
	
	private ResponseEntity<ErrorResponseDto> buildResponse(Exception ex, HttpStatus status) {
		ErrorResponseDto response = new ErrorResponseDto(
				status.value(),
				ex.getMessage(),
				ZonedDateTime.now());
		return ResponseEntity.status(status).body(response);
	}
}