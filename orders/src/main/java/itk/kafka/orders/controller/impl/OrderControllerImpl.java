package itk.kafka.orders.controller.impl;

import itk.kafka.orders.controller.OrderController;
import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;
import itk.kafka.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class OrderControllerImpl implements OrderController {
	
	private final OrderService orderService;
	
	@Override
	public ResponseEntity<OrderResponseDto> create(OrderRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(orderService.create(request));
	}
}