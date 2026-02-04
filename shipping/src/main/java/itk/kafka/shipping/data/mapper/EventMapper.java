package itk.kafka.shipping.data.mapper;

import itk.kafka.shipping.data.event.OrderPaidEvent;
import itk.kafka.shipping.data.event.OrderShippedEvent;
import itk.kafka.shipping.data.mapper.decorator.EventMapperDecorator;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants.ComponentModel;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(componentModel = ComponentModel.SPRING, uses = EventMapperDecorator.class)
@DecoratedWith(EventMapperDecorator.class)
public interface EventMapper {
	
	@Mapping(target = "type", ignore = true)
	OrderShippedEvent mapEvent(OrderPaidEvent order);
}