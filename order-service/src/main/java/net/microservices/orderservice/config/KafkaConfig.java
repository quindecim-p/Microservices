package net.microservices.orderservice.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Value("${spring.kafka.order_created.name}")
    private String orderCreated;

    @Value("${spring.kafka.user_rollback.name}")
    private String userRollback;

    @Bean
    public NewTopic balanceApprovedTopic() {
        return TopicBuilder.name(orderCreated).build();
    }

    @Bean
    public NewTopic userRollbackTopic() {
        return TopicBuilder.name(userRollback).build();
    }

}
