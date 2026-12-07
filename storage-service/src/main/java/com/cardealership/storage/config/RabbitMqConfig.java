package com.cardealership.storage.config;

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
    public Queue storageApprovalQueue(RabbitMqProperties properties) {
        return new Queue(properties.storageApprovalQueue(), true);
    }

    @Bean
    public Binding storageApprovalBinding(Queue storageApprovalQueue,
                                          DirectExchange orderExchange,
                                          RabbitMqProperties properties) {
        return BindingBuilder.bind(storageApprovalQueue)
                .to(orderExchange)
                .with(properties.orderSentRoutingKey());
    }

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
