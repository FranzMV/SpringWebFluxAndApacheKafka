package init;

import java.time.LocalDateTime;

import components.Producer;

public class LauncherProducer {

	public static void main(String[] args) {

		Producer producer =new Producer();

		for(int i=1;i<=10;i++) {

			producer.send("topicTest", "Mensaje generado a las "+LocalDateTime.now()+" para topicTest");

			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		producer.close();
	}
}
