package itk.kafka.notifications.service.impl;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.enums.OrderStatus;
import itk.kafka.notifications.data.event.OrderNotificationEvent;
import itk.kafka.notifications.data.event.OrderShippedEvent;
import itk.kafka.notifications.data.event.abstraction.Event;
import itk.kafka.notifications.data.mapper.EventMapper;
import itk.kafka.notifications.data.repository.EventRepository;
import itk.kafka.notifications.properties.KafkaProperties;
import itk.kafka.notifications.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
	
	private final KafkaProperties properties;
	private final EventRepository eventRepository;
	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final EventMapper eventMapper;
	
	@Override
	@Transactional
	public ProcessedEvent saveEvent(OrderShippedEvent event) {
		boolean isProcessed = eventRepository.existsByOrderId(event.getOrderId());
		if (!isProcessed) {
			ProcessedEvent processedEvent = eventMapper.processEvent(event);
			
			return eventRepository.save(processedEvent);
		}
		return null;
	}
	
	@Override
	public Set<UUID> sendEvent(List<ProcessedEvent> events) {
		Set<UUID> sentEventsIds = new HashSet<>();
		String topic = properties.getCustomerNotifyTopic();
		try {
			events.forEach(e -> {
				Event payload = eventMapper.mapToEvent(e);
				String key = e.getCustomerId().toString();
				
				kafkaTemplate.send(topic, key, payload);
				sentEventsIds.add(e.getOrderId());
			});
		}
		catch(Exception e) {
			log.error("Error sending event to topic: {}", topic, e);
		}
		return sentEventsIds;
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<ProcessedEvent> findEventsByStatus(OrderStatus status) {
		return eventRepository.findAllByOrderStatus(OrderStatus.SHIPPED);
	}
	
	@Override
	@Transactional(isolation = Isolation.SERIALIZABLE)
	public void saveEvents(List<ProcessedEvent> events) {
		eventRepository.saveAll(events);
	}
}