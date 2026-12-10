package br.com.rabbitmq.adapters.in.amqp;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import br.com.rabbitmq.domain.ports.in.ListenMessageUseCase;

/**
 * AMQP input adapter: consumes messages from the queue and delegates to
 * the domain use case.
 */
@Component
public class MessageListenerAdapter {

    private final ListenMessageUseCase listenMessageUseCase;

    public MessageListenerAdapter(ListenMessageUseCase listenMessageUseCase) {
        this.listenMessageUseCase = listenMessageUseCase;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue:teste}")
    public void listenMessage(String data) {
        listenMessageUseCase.onMessage(data);
    }
}
