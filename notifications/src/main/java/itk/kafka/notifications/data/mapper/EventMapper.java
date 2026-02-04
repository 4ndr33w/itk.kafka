package itk.kafka.notifications.data.mapper;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.event.OrderNotificationEvent;
import itk.kafka.notifications.data.event.OrderShippedEvent;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants.ComponentModel;
import org.mapstruct.ReportingPolicy;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = ComponentModel.SPRING,
		unmappedTargetPolicy = ReportingPolicy.IGNORE,
		unmappedSourcePolicy = ReportingPolicy.IGNORE
)
public interface EventMapper {
	
	ProcessedEvent processEvent(OrderShippedEvent event);
	OrderNotificationEvent mapToEvent(ProcessedEvent event);
}