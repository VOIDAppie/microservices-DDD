package nl.hu.inno.hulp.internship_aprovement_proces.messaging_configuration;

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

    @Value("${rabbitmq.proposal.queue.name}")
    private String proposalQueue;

    @Value("${rabbitmq.proposal.exchange.name}")
    private String proposalExchange;

    @Value("${rabbitmq.proposal.routing.key}")
    private String proposalKey;

    @Bean
    public Queue proposalQueue() {
        return QueueBuilder.durable(proposalQueue).build();
    }

    @Bean
    public Exchange proposalExchange() {
        return new DirectExchange(proposalExchange);
    }

    @Bean public Binding bindingProposal() {
        return BindingBuilder.bind(this.proposalQueue())
                .to(this.proposalExchange())
                .with(proposalKey)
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
