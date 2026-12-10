package br.com.rabbitmq.adapters.out.amqp;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import br.com.rabbitmq.domain.ports.out.MessagePublisherPort;

/**
 * AMQP output adapter: publishes messages with RabbitTemplate.
 */
@Component
public class RabbitMessagePublisher implements MessagePublisherPort {

    private final RabbitTemplate rabbitTemplate;

    public RabbitMessagePublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @Override
    public void publish(String queue, String content) {
        rabbitTemplate.convertAndSend(queue, content);
    }
}
