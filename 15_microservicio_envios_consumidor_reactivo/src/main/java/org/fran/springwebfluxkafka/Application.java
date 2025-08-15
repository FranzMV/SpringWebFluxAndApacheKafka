package org.fran.springwebfluxkafka;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.fran.springwebfluxkafka.model.Delivery;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.r2dbc.repository.config.EnableR2dbcRepositories;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.config.KafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@EnableKafka
@EnableR2dbcRepositories
@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		SpringApplication.run(Application.class, args);
	}


	/** TODO Toda esta configuracion iria MEJOR en una carpeta config y en una clase KafkaConfig
	 *Bean que crea un ConsumerFactory para deserializar los mensajes de kafka
	 * @return ConsumerFactory<String, Delivery> con la configuración de deserialización
	 */
	@Bean
	public ConsumerFactory<String, Delivery> consumerFactory() {
		Map<String,Object> properties = new HashMap<>();
		properties.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
		properties.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
		properties.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
		properties.put(JsonDeserializer.USE_TYPE_INFO_HEADERS,"false");
		properties.put(JsonDeserializer.VALUE_DEFAULT_TYPE, Delivery.class.getName());
		return  new DefaultKafkaConsumerFactory<>(properties);
	}


	/**TODO Toda esta configuracion iria MEJOR en una carpeta config y en una clase KafkaConfig
	 * Bean que crea un KafkaListenerContainerFactory para escuchar los mensajes de kafka
	 * @return KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<String,Delivery>> con la configuración de escucha
	 */
	@Bean
	KafkaListenerContainerFactory<ConcurrentMessageListenerContainer<String,Delivery>>kafkaListenerContainerFactory(){
		ConcurrentKafkaListenerContainerFactory<String,Delivery> factory = new ConcurrentKafkaListenerContainerFactory<>();
		factory.setConsumerFactory(consumerFactory());
		return factory;
	}
}
