package com.cardealership.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(RabbitMqProperties.class)
public class RabbitMqConfig {

    @Bean
    public DirectExchange orderExchange(RabbitMqProperties properties) {
        return new DirectExchange(properties.exchange(), true, false);
    }

    @Bean
    public Queue orderApprovedQueue(RabbitMqProperties properties) {
        return new Queue(properties.orderApprovedQueue(), true);
    }

    @Bean
    public Queue orderRejectedQueue(RabbitMqProperties properties) {
        return new Queue(properties.orderRejectedQueue(), true);
    }

    @Bean
    public Binding orderApprovedBinding(Queue orderApprovedQueue,
                                        DirectExchange orderExchange,
                                        RabbitMqProperties properties) {
        return BindingBuilder.bind(orderApprovedQueue)
                .to(orderExchange)
                .with(properties.orderApprovedRoutingKey());
    }

    @Bean
    public Binding orderRejectedBinding(Queue orderRejectedQueue,
                                        DirectExchange orderExchange,
                                        RabbitMqProperties properties) {
        return BindingBuilder.bind(orderRejectedQueue)
                .to(orderExchange)
                .with(properties.orderRejectedRoutingKey());
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
