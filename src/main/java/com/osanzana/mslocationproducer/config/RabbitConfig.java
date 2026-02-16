package com.osanzana.mslocationproducer.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String LOCATION_QUEUE = "location.queue";
    public static final String LOCATION_EXCHANGE = "location.exchange";
    public static final String LOCATION_ROUTING_KEY = "location.routingKey";

    @Bean
    public RabbitAdmin rabbitAdmin(ConnectionFactory connectionFactory) {
        return new RabbitAdmin(connectionFactory);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public Queue locationQueue() {
        return new Queue(LOCATION_QUEUE, true);
    }

    @Bean
    public TopicExchange locationExchange() {
        return new TopicExchange(LOCATION_EXCHANGE);
    }

    @Bean
    public Binding locationBinding() {
        return BindingBuilder
                .bind(locationQueue())
                .to(locationExchange())
                .with(LOCATION_ROUTING_KEY);
    }
}
