package nl.hu.inno.hulp.messaging;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class Consumer {
    //TODO: Gebruik de @RabbitListener annotatie op een methode om berichten op te kunnen halen.
    //We doen in deze oefening niets met 'exchanges', dus je kunt gewoon de queue-naam gebruiken
    @RabbitListener(queues = "queue-name")
    public void receiveMessage(MessageContent message) {
        // Log the received message
        System.out.println("Received message: " + message);
    }

}
