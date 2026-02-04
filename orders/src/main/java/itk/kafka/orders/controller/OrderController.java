package itk.kafka.orders.controller;

import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/orders")
public interface OrderController {
	
	@PostMapping
	ResponseEntity<OrderResponseDto> create(@RequestBody OrderRequestDto request);
}