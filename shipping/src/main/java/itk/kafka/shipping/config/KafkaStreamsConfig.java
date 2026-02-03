package itk.kafka.shipping.config;

import itk.kafka.shipping.data.enums.OrderStatus;
import itk.kafka.shipping.data.event.OrderPaidEvent;
import itk.kafka.shipping.data.event.OrderShippedEvent;
import itk.kafka.shipping.data.mapper.EventMapper;
import itk.kafka.shipping.properties.KafkaProperties;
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
	public KStream<String, OrderShippedEvent> paymentStream(
			StreamsBuilder streamsBuilder,
			KafkaProperties kafkaProperties,
			EventMapper eventMapper
	) {
		KStream<String, OrderShippedEvent> stream = streamsBuilder
				.stream(
						kafkaProperties.getOrderPayed(),
						Consumed.with(Serdes.String(), JsonSerdes.forClass(OrderPaidEvent.class)))
				.filter((k, v) -> { return v.getOrderStatus() == OrderStatus.PAID;})
				.peek( (k, v) -> { log.info("Получен оплаченный заказ с ключом {} и значением {}", k, v.toString()); })
				.mapValues(eventMapper::mapEvent)
				.peek((k, v) -> { log.info("Прибыл обработанный заказ {}", k); });
		
		stream.to(
				kafkaProperties.getOrderSent(),
				Produced.with(Serdes.String(),JsonSerdes.forClass(OrderShippedEvent.class)));
		
		return stream;
	}
}