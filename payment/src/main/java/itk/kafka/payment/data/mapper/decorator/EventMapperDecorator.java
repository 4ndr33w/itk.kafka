package itk.kafka.payment.data.mapper.decorator;

import itk.kafka.payment.data.enums.OrderStatus;
import itk.kafka.payment.data.event.OrderCreatedEvent;
import itk.kafka.payment.data.event.OrderPaidEvent;
import itk.kafka.payment.data.mapper.EventMapper;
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
	public OrderPaidEvent mapToPayedEvent(OrderCreatedEvent order) {
		OrderPaidEvent event = delegate.mapToPayedEvent(order);

		event.setType("OrderPaidEvent"); // при сериализации не меняется автоматом с OrderCreatedEvent на OrderPaidEvent
		event.setOrderStatus(OrderStatus.PAID);
		event.setPaymentId(UUID.randomUUID());
		event.setPaymentDate(ZonedDateTime.now());
		
		return event;
	}
}