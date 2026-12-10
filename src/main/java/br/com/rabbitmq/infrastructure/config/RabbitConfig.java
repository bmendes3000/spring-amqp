package br.com.rabbitmq.infrastructure.config;

import org.springframework.amqp.core.Queue;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import br.com.rabbitmq.domain.ports.in.ListenMessageUseCase;
import br.com.rabbitmq.domain.ports.in.MessageUseCase;
import br.com.rabbitmq.domain.ports.out.MessagePublisherPort;
import br.com.rabbitmq.domain.service.ListenMessageService;
import br.com.rabbitmq.domain.service.MessageService;

/**
 * Infrastructure wiring: declares the queue (created on the broker by the
 * auto-configured RabbitAdmin) and wires the pure domain services to the
 * adapters. This is the only place that knows about Spring.
 */
@Configuration
public class RabbitConfig {

    @Bean
    public Queue queue(@Value("${app.rabbitmq.queue:teste}") String queueName) {
        return new Queue(queueName);
    }

    @Bean
    public MessageUseCase messageUseCase(MessagePublisherPort publisher) {
        return new MessageService(publisher);
    }

    @Bean
    public ListenMessageUseCase listenMessageUseCase() {
        return new ListenMessageService();
    }
}
