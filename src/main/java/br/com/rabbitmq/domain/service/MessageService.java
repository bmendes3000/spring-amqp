package br.com.rabbitmq.domain.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.rabbitmq.domain.ports.in.MessageUseCase;
import br.com.rabbitmq.domain.ports.out.MessagePublisherPort;

/**
 * Domain service for sending messages. It knows nothing about RabbitMQ;
 * publishing is delegated to the output port.
 */
public class MessageService implements MessageUseCase {

    private static final Logger log = LoggerFactory.getLogger(MessageService.class);

    private final MessagePublisherPort publisher;

    public MessageService(MessagePublisherPort publisher) {
        this.publisher = publisher;
    }

    @Override
    public void send(String queue, String content) {
        publisher.publish(queue, content);
        log.info("[x] Sent '{}' to queue '{}'", content, queue);
    }
}
