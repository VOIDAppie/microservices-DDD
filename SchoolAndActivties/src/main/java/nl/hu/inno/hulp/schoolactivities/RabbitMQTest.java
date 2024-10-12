package nl.hu.inno.hulp.schoolactivities;

import nl.hu.inno.hulp.schoolactivities.rabbitmq.RabbitMQProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;

@Component
public class RabbitMQTest implements CommandLineRunner {

    private final RabbitMQProducer rabbitMQProducer;

    public RabbitMQTest(RabbitMQProducer rabbitMQProducer) {
        this.rabbitMQProducer = rabbitMQProducer;
    }

    public static void main(String[] args){
        SpringApplication.run(RabbitMQTest.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        rabbitMQProducer.sendMessage("Connected!");
    }
}
