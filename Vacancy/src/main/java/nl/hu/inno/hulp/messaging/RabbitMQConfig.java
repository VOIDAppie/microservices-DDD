package nl.hu.inno.hulp.messaging;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // Activity Configuration
    @Value("${rabbitmq.activity.exchange.name}")
    private String activityExchange;
    @Value("${rabbitmq.activity.queue.name}")
    private String activityQueue;
    @Value("${rabbitmq.activity.routing.key}")
    private String activityKey;

    // Student and Proposal Queues
    @Value("${rabbitmq.student.queue.name}")
    private String studentQueue;
    @Value("${rabbitmq.proposal.queue.name}")
    private String proposalQueue;

    // Vacancy Configuration
    @Value("${rabbitmq.vacancy.exchange.name}")
    private String vacancyExchange;
    @Value("${rabbitmq.vacancy.queue.name}")
    private String vacancyQueue;
    @Value("${rabbitmq.vacancy.routing.key}")
    private String vacancyRoutingKey;

    // Internship Configuration
    @Value("${rabbitmq.internship.exchange.name}")
    private String internshipExchange;
    @Value("${rabbitmq.internship.queue.name}")
    private String internshipQueue;
    @Value("${rabbitmq.internship.routing.key}")
    private String internshipRoutingKey;

    // Internship Company Configuration
    @Value("${rabbitmq.internshipcompany.exchange.name}")
    private String internshipcompanyExchange;
    @Value("${rabbitmq.internshipcompany.queue.name}")
    private String internshipCompanyQueue;
    @Value("${rabbitmq.internshipcompany.routing.key}")
    private String internshipcompanyRoutingKey;

    // Activity Queue and Exchange
    @Bean public Queue activityQueue() {
        return new Queue(activityQueue, true);
    }

    @Bean public DirectExchange activityExchange() {
        return new DirectExchange(activityExchange);
    }

    @Bean public Binding bindingActivity() {
        return BindingBuilder.bind(this.activityQueue())
                .to(this.activityExchange())
                .with(activityKey);
    }

    // Student and Proposal Queues
    @Bean public Queue studentQueue() {
        return new Queue(studentQueue, true);
    }

    @Bean public Queue proposalQueue() {
        return new Queue(proposalQueue, true);
    }

    // Vacancy Queue and Exchange
    @Bean public Queue vacancyQueue() {
        return new Queue(vacancyQueue, true);
    }

    @Bean public DirectExchange vacancyExchange() {
        return new DirectExchange(vacancyExchange);
    }

    @Bean public Binding bindingVacancy() {
        return BindingBuilder.bind(this.vacancyQueue())
                .to(this.vacancyExchange())
                .with(vacancyRoutingKey);
    }

    // Internship Queue and Exchange
    @Bean
    public Queue internshipQueue() {
        return new Queue(internshipQueue, true);
    }

    @Bean public DirectExchange internshipExchange() {
        return new DirectExchange(internshipExchange);
    }

    @Bean public Binding bindingInternship() {
        return BindingBuilder.bind(this.internshipQueue())
                .to(this.internshipExchange())
                .with(internshipRoutingKey);
    }

    // Internship Company Queue and Exchange
    @Bean public Queue internshipCompanyQueue() {
        return new Queue(internshipCompanyQueue, true);
    }

    @Bean public DirectExchange internshipCompanyExchange() {
        return new DirectExchange(internshipcompanyExchange);
    }

    @Bean public Binding bindingInternshipCompany() {
        return BindingBuilder.bind(this.internshipCompanyQueue())
                .to(this.internshipCompanyExchange())
                .with(internshipcompanyRoutingKey);
    }

    // Message Converter
    @Bean public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // RabbitTemplate Configuration
    @Bean public AmqpTemplate amqpTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        rabbitTemplate.setMessageConverter(messageConverter());
        return rabbitTemplate;
    }
}
