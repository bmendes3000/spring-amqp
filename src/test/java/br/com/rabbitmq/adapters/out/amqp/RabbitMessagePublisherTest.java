package br.com.rabbitmq.adapters.out.amqp;

import static org.assertj.core.api.Assertions.assertThat;

import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import br.com.rabbitmq.domain.ports.out.MessagePublisherPort;

/**
 * Integration test for the AMQP publisher, running against a real
 * RabbitMQ (see the {@code test} profile and the CI service). The
 * listener is not started in tests, so the published message can be
 * received directly from the queue.
 */
@SpringBootTest
@ActiveProfiles("test")
class RabbitMessagePublisherTest {

    @Autowired
    private MessagePublisherPort publisher;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Test
    void publishSendsMessageToTheQueue() {
        publisher.publish("teste", "hello");

        Message received = rabbitTemplate.receive("teste", 5_000);

        assertThat(received).isNotNull();
        assertThat(new String(received.getBody(), StandardCharsets.UTF_8)).isEqualTo("hello");
    }
}
