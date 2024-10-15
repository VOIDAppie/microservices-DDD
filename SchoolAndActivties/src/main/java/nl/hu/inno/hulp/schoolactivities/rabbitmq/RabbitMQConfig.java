package nl.hu.inno.hulp.schoolactivities.rabbitmq;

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

    @Value("${rabbitmq.internship.queue.name}")
    private String internshipQueue;

    @Value("${rabbitmq.internshipcompany.queue.name}")
    private String internshipCompanyQueue;

    @Value("${rabbitmq.vacancy.queue.name}")
    private String vacancyQueue;

    @Bean public Queue activityQue() {return new Queue(activityQueue, false);}

    @Bean public Queue internshipQue() { return new Queue(internshipQueue, false);}

    @Bean public Queue internshipCompanyQue() { return new Queue(internshipCompanyQueue, false);}

    @Bean public Queue vacancyQue() { return new Queue(vacancyQueue, false);}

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
