package itk.kafka.orders.kafka.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@ConfigurationProperties(prefix = "kafka")
public record KafkaTopicProperties(
		Topics topics,
		Long messageLifetime
) {
	public record Topics(
			TopicConfig OrderCreated,
			TopicConfig OrderPaid,
			TopicConfig OrderSent
	) {}
	
	public record TopicConfig(
			String name,
			int partitions,
			short replicationFactor
	) {}
}