package itk.kafka.orders.data.mapper;

import itk.kafka.orders.data.dto.request.OrderRequestDto;
import itk.kafka.orders.data.dto.response.OrderResponseDto;
import itk.kafka.orders.data.entity.Order;
import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.event.OrderCreatedEvent;
import itk.kafka.orders.data.mapper.decorator.OrderMapperDecorator;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
uses = OrderMapperDecorator.class)
@DecoratedWith(OrderMapperDecorator.class)
public interface OrderMapper {
	
	Order toEntity(OrderRequestDto request);
	OrderResponseDto toDto(Order order);
	Outbox toOutbox(Order order);
	
	@Mapping(target = "orderId", source = "id")
	OrderCreatedEvent toEvent(Order order);
}