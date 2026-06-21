package com.deepak.mail.Config;

import java.util.Map;

import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JacksonJsonDeserializer;

import com.deepak.mail.dto.Maildto;

import lombok.RequiredArgsConstructor;

@Configuration
@RequiredArgsConstructor
public class kafkaconsumerConfig {
  private final KafkaProperties kafkaProperties;
  @Bean
  public ConcurrentKafkaListenerContainerFactory<String,Maildto> concurrentKafkaListenerContainerFactory() {
   ConcurrentKafkaListenerContainerFactory<String,Maildto> concurrentKafkaListenerContainerFactory=new ConcurrentKafkaListenerContainerFactory<>();
   concurrentKafkaListenerContainerFactory.setConsumerFactory(consumerFactory());
   concurrentKafkaListenerContainerFactory.getContainerProperties().setObservationEnabled(true);
   return concurrentKafkaListenerContainerFactory;
  }
  @Bean 
  public ConsumerFactory<String,Maildto> consumerFactory () {
    Map<String,Object> map=kafkaProperties.buildConsumerProperties();
    map.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG,StringDeserializer.class);
    map.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG,JacksonJsonDeserializer.class);
    return new DefaultKafkaConsumerFactory<>(map);
  }
}
