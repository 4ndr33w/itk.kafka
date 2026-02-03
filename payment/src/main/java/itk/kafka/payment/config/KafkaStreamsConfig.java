package itk.kafka.payment.config;

import itk.kafka.payment.data.enums.OrderStatus;
import itk.kafka.payment.data.event.OrderCreatedEvent;
import itk.kafka.payment.data.event.OrderPaidEvent;
import itk.kafka.payment.data.mapper.EventMapper;
import itk.kafka.payment.properties.KafkaProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.StreamsBuilder;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Produced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.EnableKafkaStreams;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Slf4j
@Configuration
@EnableKafkaStreams
@RequiredArgsConstructor
public class KafkaStreamsConfig {
	
	@Bean
	public KStream<String, OrderPaidEvent> paymentStream(
			StreamsBuilder streamsBuilder,
			KafkaProperties kafkaProperties,
			EventMapper eventMapper
	) {
		KStream<String, OrderPaidEvent> stream = streamsBuilder
				.stream(
						kafkaProperties.getOrderCreated(),
						Consumed.with(Serdes.String(), JsonSerdes.forClass(OrderCreatedEvent.class)))
				.filter((k, v) -> { return v.getOrderStatus() == OrderStatus.CREATED;})
				.peek( (k, v) -> { log.info("Получен заказ с ключом {} и значением {}", k, v.toString()); })
				.mapValues(eventMapper::mapToPayedEvent)
				.peek((k, v) -> { log.info("Оплачен заказ {}", k); });
		
		stream.to(
				kafkaProperties.getOrderPayed(),
				Produced.with(Serdes.String(),JsonSerdes.forClass(OrderPaidEvent.class)));
		
		return stream;
	}
}