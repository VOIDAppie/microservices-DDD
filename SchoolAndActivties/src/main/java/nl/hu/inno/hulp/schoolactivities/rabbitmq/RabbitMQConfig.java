package nl.hu.inno.hulp.schoolactivities.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//source - https://www.geeksforgeeks.org/spring-boot-rabbitmq-configuration/
@Configuration
public class RabbitMQConfig
{

    private final String queue = "Queue1";

    private final String exchange = "Exchange1";

    private final String routingKey = "RoutingKey1";

    @Bean public Queue queue()
    {
        return new Queue(queue, false);
    }

    @Bean public Exchange exchange()
    {
        return new DirectExchange(exchange);
    }

    @Bean public Binding binding(Queue queue, Exchange exchange)
    {
        return BindingBuilder.bind(queue)
                .to(exchange)
                .with(routingKey)
                .noargs();
    }
}
