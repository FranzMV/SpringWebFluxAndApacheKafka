package components;

import java.util.Properties;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;

public class Producer {

	//Producer class to send messages to Kafka
	private final KafkaProducer<String,String> producer;

	//Constructor
	public Producer() {
		Properties props=new Properties(); //Properties object to set the configuration of the producer
		props.put("bootstrap.servers", "localhost:9092");
		props.put("key.serializer", "org.apache.kafka.common.serialization.StringSerializer");
		props.put("value.serializer", "org.apache.kafka.common.serialization.StringSerializer");//Serializa cadena de caracteres
		producer=new KafkaProducer<String, String>(props);//Instanciamos el productor de Kafka
	}

	/**
	 * Envía un mensaje al topic especificado en Kafka.
	 *
	 * @param topic   El nombre del topic al que se enviará el mensaje.
	 * @param message El mensaje que se enviará.
	 */
	public void send(String topic, String message) {
		producer.send(new ProducerRecord<String, String>(topic,message));
	}

	/**
	 * Cierra el productor de Kafka y libera los recursos asociados.
	 */
	public void close() {
		producer.close();
	}
}
