package components;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.apache.kafka.clients.consumer.KafkaConsumer;

public class Consumer {

	private final KafkaConsumer<String, String> consumer;

	/**
	 * Constructor de la clase Consumer.
	 * Configura las propiedades necesarias para el consumidor de Kafka y lo inicializa.
	 */
	public Consumer() {
		Properties props =new Properties();
		// Configura la dirección del servidor de Kafka
		props.put("bootstrap.servers", "localhost:9092");
		// Configura el identificador del grupo de consumidores
		props.put("group.id", "grupoA");
		// Configura el deserializador para las claves de los mensajes
		props.put("key.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
		// Configura el deserializador para los valores de los mensajes
		props.put("value.deserializer", "org.apache.kafka.common.serialization.StringDeserializer");
		// Inicializa el consumidor de Kafka con las propiedades configuradas
		consumer = new KafkaConsumer<String, String>(props);
	}

	/**
	 * Suscribe el consumidor al topic especificado y procesa los mensajes recibidos.
	 *
	 * @param topic El nombre del topic al que se suscribirá el consumidor.
	 */
	public void subscribe(String topic) {

		consumer.subscribe(List.of(topic));

		while(true) {
			//Preguntamos si hay mensajes cada 200 milisegundos
			ConsumerRecords<String, String> records = consumer.poll(Duration.ofMillis(200));

			for(ConsumerRecord<String,String> record:records){
				System.out.println(record.value());
			}
		}
	}
}
