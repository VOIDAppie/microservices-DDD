package nl.hu.inno.hulp;

import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    @Bean
    public MessageConverter jsonMessageConverter(){
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public Queue internshipQueue(){
        return QueueBuilder.durable("InternLogInternshipRegistrationQueue").build();
    }
    @Bean
    public Exchange internshipExchange() {
        return new DirectExchange("internship-exchange-name");
    }

    @Bean
    public Binding bindingInternship(){
        return BindingBuilder
                .bind(this.internshipQueue())
                .to(this.internshipExchange())
                .with("internship-routing-key")
                .noargs();
    }
}
