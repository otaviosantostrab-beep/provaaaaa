package com.senac.calcularetangulob.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.handler.annotation.Payload;

@Configuration
public class MQConfig {
    @Bean
    public Queue queue(){
        return new Queue("retangulo", true);
    }

    @RabbitListener(queues = "retangulo")
    public void receive(@Payload String fileBody) {
        System.out.println("Message " + fileBody);
    }
}
