package itk.kafka.orders.service.scheduler;

import itk.kafka.orders.data.entity.Outbox;
import itk.kafka.orders.data.enums.EventStatus;
import itk.kafka.orders.data.repository.OutboxRepository;
import itk.kafka.orders.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaScheduler {
	
	private final OutboxRepository outboxRepository;
	private final EventService eventService;
	
	@Async("asyncExecutor")
	@Scheduled(fixedRateString = "${scheduler.fixed-rate-ms}")
	@SchedulerLock(
			name = "KafkaScheduler.publishEvent",
			lockAtMostFor = "${scheduler.lock-at-most-for}",
			lockAtLeastFor = "${scheduler.lock-at-least-for}"
	)
	public void publishEvent() {
		log.debug("KafkaScheduler: publishEvent. Thread: {}", Thread.currentThread().getName());
		
		List<Outbox> events = outboxRepository.findAllByStatus(EventStatus.CREATED);
		
		if(!events.isEmpty()) {
			log.debug("KafkaScheduler: publishEvent: events: {}", events);
			events.forEach(eventService::sendEvent);
		}
	}
}