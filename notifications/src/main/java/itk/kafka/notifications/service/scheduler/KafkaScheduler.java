package itk.kafka.notifications.service.scheduler;

import itk.kafka.notifications.data.entity.ProcessedEvent;
import itk.kafka.notifications.data.enums.OrderStatus;
import itk.kafka.notifications.data.repository.EventRepository;
import itk.kafka.notifications.service.EventService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaScheduler {
	
	private final EventRepository eventRepository;
	private final EventService eventService;
	
	@Async
	@Scheduled(fixedRateString = "${scheduler.fixed-rate-ms}")
	@SchedulerLock(
			name = "KafkaScheduler.publishEvent",
			lockAtMostFor = "${scheduler.lock-at-most-for}",
			lockAtLeastFor = "${scheduler.lock-at-least-for}"
	)
	public void publishEvent() {
		log.debug("KafkaScheduler: publishEvent. Thread: {}", Thread.currentThread().getName());
		
		List<ProcessedEvent> events = eventRepository.findAllByOrderStatus(OrderStatus.SHIPPED);

		if(!events.isEmpty()) {
			log.debug("KafkaScheduler: publishEvent: events: {}", events);
			Set<UUID> sentOrderIds = eventService.sendEvent(events);
			
			List<ProcessedEvent> processedEvents = events.stream()
							.filter(e -> sentOrderIds.contains(e.getOrderId()))
							.peek(e -> e.setOrderStatus(OrderStatus.PROCESSED))
									.toList();
			
			eventService.saveEvents(processedEvents);
		}
	}
}