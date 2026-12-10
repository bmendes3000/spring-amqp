package br.com.rabbitmq.domain.service;

import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.rabbitmq.domain.ports.out.MessagePublisherPort;

/**
 * Unit tests for the domain service, without Spring.
 */
@ExtendWith(MockitoExtension.class)
class MessageServiceTest {

    @Mock
    private MessagePublisherPort publisher;

    @Test
    void sendPublishesToTheGivenQueue() {
        MessageService service = new MessageService(publisher);

        service.send("teste", "Test Message");

        verify(publisher).publish("teste", "Test Message");
    }
}
