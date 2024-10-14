package nl.hu.inno.hulp.internship_aprovement_proces.rabbit_mq;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    @Value("${rabbitmq.activity.exchange.name}")
    private String activityExchange;

    @Value("${rabbitmq.activity.queue.name}")
    private String activityQueue;

    @Value("${rabbitmq.activity.routing.key}")
    private String activityKey;

    @Bean
    public Queue activityQue()
    {
        return new Queue(activityQueue, false);
    }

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
