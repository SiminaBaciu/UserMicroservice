package main.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "shelter.animal.events";

    @Bean
    public FanoutExchange animalEventsExchange() {
        return new FanoutExchange(EXCHANGE);
    }

    @Bean
    public AnonymousQueue userInstanceQueue() {
        return new AnonymousQueue();
    }

    @Bean
    public Binding bind(AnonymousQueue userInstanceQueue, FanoutExchange animalEventsExchange) {
        return BindingBuilder.bind(userInstanceQueue).to(animalEventsExchange);
    }
}
