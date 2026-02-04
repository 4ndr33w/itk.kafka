package itk.kafka.orders.data.mapper.decorator;

import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;
import itk.kafka.orders.data.entity.Order;
import itk.kafka.orders.data.entity.Product;
import itk.kafka.orders.data.event.OrderCreatedEvent;
import itk.kafka.orders.data.mapper.OrderMapper;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Component
@Primary
@Setter
public abstract class OrderMapperDecorator implements OrderMapper {
	
	@Autowired
	@Qualifier("delegate")
	private OrderMapper delegate;
	
	@Override
	public OrderResponseDto toDto(Order order) {
		List<UUID> productIds = order.getProducts().stream()
				.map(Product::getId)
				.toList();
		
		return new OrderResponseDto(
				order.getId(),
				order.getCustomerId(),
				productIds,
				order.getOrderDate(),
				order.getShippingAddress(),
				order.getOrderStatus()
		);
	}
	
	@Override
	public Order toEntity(OrderRequestDto request) {
		Order order = delegate.toEntity(request);
		
		BigDecimal totalPrice = order.getProducts().stream()
				.map(Product::getPrice)
				.reduce(BigDecimal.ZERO, BigDecimal::add);
		
		order.setTotalPrice(totalPrice);
		
		return order;
	}
	
	@Override
	public OrderCreatedEvent toEvent(Order order) {
		OrderCreatedEvent event = delegate.toEvent(order);
		List<UUID> productIds = order.getProducts().stream()
				.map(Product::getId)
				.toList();

		event.setProductIds(productIds);
		
		return event;
	}
}