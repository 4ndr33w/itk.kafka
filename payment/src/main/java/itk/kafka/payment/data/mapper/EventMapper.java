package itk.kafka.payment.data.mapper;

import itk.kafka.payment.data.event.OrderCreatedEvent;
import itk.kafka.payment.data.event.OrderPaidEvent;
import itk.kafka.payment.data.mapper.decorator.EventMapperDecorator;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = MappingConstants.ComponentModel.SPRING,
uses = EventMapperDecorator.class)
@DecoratedWith(EventMapperDecorator.class)
public interface EventMapper {
	
	@Mapping(target = "type", ignore = true)
	OrderPaidEvent mapToPayedEvent(OrderCreatedEvent order);
}