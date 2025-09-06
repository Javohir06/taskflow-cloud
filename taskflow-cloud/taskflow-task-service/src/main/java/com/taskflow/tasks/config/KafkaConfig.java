package com.taskflow.tasks.config;

import com.taskflow.events.TaskCreatedEvent;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConfig {

    @Bean
    public ProducerFactory<String, TaskCreatedEvent> producerFactory() {
        Map<String, Object> configProps = new HashMap<>();
        configProps.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        configProps.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        configProps.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, "org.springframework.kafka.support.serializer.JsonSerializer");
        return new DefaultKafkaProducerFactory<>(configProps);
    }

    // @Bean
    // public KafkaTemplate<String, TaskCreatedEvent> kafkaTemplate() {
    //     return new KafkaTemplate<>(producerFactory());
    // }
    
    
    @Bean
public KafkaTemplate<String, TaskCreatedEvent> kafkaTemplate(ProducerFactory<String, TaskCreatedEvent> producerFactory) {
    return new KafkaTemplate<>(producerFactory);
}
    
}