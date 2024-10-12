package nl.hu.inno.hulp.schoolactivities.rabbitmq;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//source - https://www.geeksforgeeks.org/spring-boot-rabbitmq-configuration/
@Configuration
public class RabbitMQConfig
{

    private final String queue = "Queue1";

    private final String exchange = "Exchange1";

    private final String routingKey = "RoutingKey1";

    // ------------------------------------------------

    private final String activityQueue = "ActivityQueue";

    private final String activityKey = "ActivityKey";

    @Bean public Queue queue()
    {
        return new Queue(queue, false);
    }

    @Bean public Queue activityQue()
    {
        return new Queue(activityQueue, false);
    }

    @Bean public Exchange exchange()
    {
        return new DirectExchange(exchange);
    }

    @Bean public Binding binding()
    {
        return BindingBuilder.bind(this.queue())
                .to(this.exchange())
                .with(routingKey)
                .noargs();
    }

    @Bean public Binding bindingActivity() {
        return BindingBuilder.bind(this.activityQue())
                .to(this.exchange())
                .with(activityKey)
                .noargs();
    }

    @Bean
    public MessageConverter messageConverter(){
        return new Jackson2JsonMessageConverter();
    }


    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
