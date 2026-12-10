package br.com.rabbitmq.domain.ports.in;

/**
 * Input port: use cases for sending messages.
 */
public interface MessageUseCase {

    /**
     * Sends a message to a queue.
     *
     * @param queue   the destination queue
     * @param content the message content
     */
    void send(String queue, String content);
}
