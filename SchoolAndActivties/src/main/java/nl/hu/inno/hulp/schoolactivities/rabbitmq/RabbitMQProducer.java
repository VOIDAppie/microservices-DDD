//package nl.hu.inno.hulp.schoolactivities.rabbitmq;
//
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
////source - https://www.geeksforgeeks.org/spring-boot-rabbitmq-configuration/
//@Component
//public class RabbitMQProducer
//{
//    @Autowired private RabbitTemplate rabbitTemplate;
//
//    public void sendMessage(String message)
//    {
//        rabbitTemplate.convertAndSend("Exchange1", "RoutingKey1", message);
//    }
//}
