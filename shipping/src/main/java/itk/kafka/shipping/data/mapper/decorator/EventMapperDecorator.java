package itk.kafka.shipping.data.mapper.decorator;

import itk.kafka.shipping.data.enums.OrderStatus;
import itk.kafka.shipping.data.event.OrderPaidEvent;
import itk.kafka.shipping.data.event.OrderShippedEvent;
import itk.kafka.shipping.data.mapper.EventMapper;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Setter
@Primary
@Component
public abstract class EventMapperDecorator implements EventMapper {
	
	@Autowired
	@Qualifier("delegate")
	private EventMapper delegate;
	
	@Override
	public OrderShippedEvent mapEvent(OrderPaidEvent order) {
		OrderShippedEvent event = delegate.mapEvent(order);
		
		event.setType("OrderShippedEvent");
		event.setOrderStatus(OrderStatus.SHIPPED);
		event.setShippedDate(ZonedDateTime.now());
		event.setShipmentId(UUID.randomUUID());
		
		return event;
	}
}