package itk.kafka.shipping.config;

import org.apache.kafka.common.serialization.Serde;
import org.apache.kafka.common.serialization.Serdes;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public class JsonSerdes {
	
	public static <T> Serde<T> forClass(Class<T> clazz) {
		JsonSerializer<T> serializer = new JsonSerializer<>();
		JsonDeserializer<T> deserializer = new JsonDeserializer<>(clazz);
		
		deserializer.addTrustedPackages("*");
		deserializer.setUseTypeHeaders(false);
		
		return Serdes.serdeFrom(serializer, deserializer);
	}
}