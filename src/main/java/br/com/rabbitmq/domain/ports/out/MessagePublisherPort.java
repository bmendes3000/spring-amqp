package br.com.rabbitmq.domain.ports.out;

/**
 * Output port: publishes messages to the messaging infrastructure.
 */
public interface MessagePublisherPort {

    /**
     * Publishes a message to a queue.
     *
     * @param queue   the destination queue
     * @param content the message content
     */
    void publish(String queue, String content);
}
