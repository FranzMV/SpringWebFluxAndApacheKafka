package init;

import components.Consumer;

public class LauncherConsumer {

	public static void main(String[] args) {

		Consumer consumer = new Consumer();
		consumer.subscribe("topicTest");
	}
}
