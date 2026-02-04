package itk.kafka.orders.kafka;

import itk.kafka.orders.kafka.properties.KafkaTopicProperties;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(KafkaTopicProperties.class)
public class KafkaRegisteredTopicConfig {
	
	private final KafkaTopicProperties kafkaTopicProperties;
	
	@Bean
	public NewTopic OrderCreatedTopic() {
		return new NewTopic(
				kafkaTopicProperties.topics().OrderCreated().name(),
				kafkaTopicProperties.topics().OrderCreated().partitions(),
				kafkaTopicProperties.topics().OrderCreated().replicationFactor());
	}
	
	@Bean
	public NewTopic OrderPaidTopic() {
		return new NewTopic(
				kafkaTopicProperties.topics().OrderPaid().name(),
				kafkaTopicProperties.topics().OrderPaid().partitions(),
				kafkaTopicProperties.topics().OrderPaid().replicationFactor());
	}
	
	@Bean
	public NewTopic OrderSentTopic() {
		return new NewTopic(
				kafkaTopicProperties.topics().OrderSent().name(),
				kafkaTopicProperties.topics().OrderSent().partitions(),
				kafkaTopicProperties.topics().OrderSent().replicationFactor());
	}
}