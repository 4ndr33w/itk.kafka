package itk.kafka.orders.service;

import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface OrderService {
	
	OrderResponseDto create(OrderRequestDto request);
	OrderResponseDto getById(UUID id);
	void deleteById(UUID id);
}