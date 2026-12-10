package br.com.rabbitmq.domain.ports.in;

/**
 * Input port: use cases for consuming messages.
 */
public interface ListenMessageUseCase {

    /**
     * Handles a message received from a queue.
     *
     * @param data the message content
     */
    void onMessage(String data);
}
