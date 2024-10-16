package nl.hu.inno.hulp.messaging;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//source - https://www.geeksforgeeks.org/spring-boot-rabbitmq-configuration/
@Configuration
public class RabbitMQConfig
{
    @Value("${rabbitmq.activity.exchange.name}")
    private String activityExchange;

    @Value("${rabbitmq.activity.queue.name}")
    private String activityQueue;

    @Value("${rabbitmq.activity.routing.key}")
    private String activityKey;

    @Value("${rabbitmq.student.queue.name}")
    private String studentQueue;

    @Value("${rabbitmq.proposal.queue.name}")
    private String proposalQueue;

    @Bean public Queue activityQue()
    {
        return new Queue(activityQueue, true);
    }

    @Bean public Queue studentQueue(){return new Queue(studentQueue, true);}

    @Bean public Queue proposalQueue(){return new Queue(proposalQueue, true);}

    @Bean public Exchange activityExchange()
    {
        return new DirectExchange(activityExchange);
    }

    @Bean public Binding bindingActivity()
    {
        return BindingBuilder.bind(this.activityQue())
                .to(this.activityExchange())
                .with(activityKey)
                .noargs();
    }


    @Bean
    public MessageConverter messageConverter()
    {
        return new Jackson2JsonMessageConverter();
    }


    @Bean
    public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory)
    {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
