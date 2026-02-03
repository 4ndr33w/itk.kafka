package itk.kafka.orders.service.impl;

import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.enums.EventStatus;
import itk.kafka.orders.data.event.abstraction.BaseEvent;
import itk.kafka.orders.data.repository.OutboxRepository;
import itk.kafka.orders.kafka.properties.KafkaTopicProperties;
import itk.kafka.orders.service.EventService;
import itk.kafka.orders.utils.Utils;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.ZonedDateTime;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {
	
	private final OutboxRepository outboxRepository;
	private final KafkaTemplate<String, Object> kafkaTemplate;
	private final KafkaTopicProperties kafkaTopicProperties;
	private final Utils utils;
	
	@Override
	@Transactional
	public void sendEvent(Outbox outboxEvent) {
		BaseEvent payload = utils.getEventPayload(outboxEvent);
		String topic = kafkaTopicProperties.topics().OrderCreated().name();
		String key = String.valueOf(payload.getCustomerId());
	
		kafkaTemplate.send(topic, key, payload);
		processSentEvents(outboxEvent);
		outboxRepository.save(outboxEvent);
	}
	
	private void processSentEvents(Outbox outbox) {
		outbox.setStatus(EventStatus.SENT);
		outbox.setRetryCount(outbox.getRetryCount() + 1);
		outbox.setSentAt(ZonedDateTime.now());
	}
}