package itk.kafka.orders.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;
import itk.kafka.orders.data.entity.Order;
import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.entity.Product;
import itk.kafka.orders.data.event.OrderCreatedEvent;
import itk.kafka.orders.data.mapper.OrderMapper;
import itk.kafka.orders.data.repository.OrderRepository;
import itk.kafka.orders.data.repository.OutboxRepository;
import itk.kafka.orders.data.repository.ProductRepository;
import itk.kafka.orders.exception.OrderNotFoundException;
import itk.kafka.orders.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

	private final ObjectMapper objectMapper;
	private final OrderRepository orderRepository;
	private final OutboxRepository outboxRepository;
	private final ProductRepository productRepository;
	private final OrderMapper orderMapper;
	
	
	@Override
	@Transactional
	public OrderResponseDto create(OrderRequestDto request) {
		Order newOrder = orderMapper.toEntity(request);
		List<Product> products = productRepository.findAllByIdIn(request.productIds());
		newOrder.setProducts(products);
		
		Order savedOrder = orderRepository.save(newOrder);
		outboxRepository.save(createOutbox(savedOrder));

		return orderMapper.toDto(savedOrder);
	}
	
	private Outbox createOutbox(Order order) {
		OrderCreatedEvent event = orderMapper.toEvent(order);
		JsonNode jsonNode = objectMapper.convertValue(event, JsonNode.class);
		
		return Outbox.builder()
				.aggregateId(order.getId())
				.payload(jsonNode)
				.build();
	}
	
	@Override
	@Transactional(readOnly = true)
	public OrderResponseDto getById(UUID id) {
		Order existingOrder = getOrderByIdOrElseThrow(id);
		
		return orderMapper.toDto(existingOrder);
	}
	
	@Override
	@Transactional
	public void deleteById(UUID id) {
		Order existingOrder = getOrderByIdOrElseThrow(id);
		
		orderRepository.delete(existingOrder);
	}
	
	private Order getOrderByIdOrElseThrow(UUID id) {
		return orderRepository.findById(id).orElseThrow(
				() -> new OrderNotFoundException("Не найден заказ с id: %s".formatted(id)));
	}
}