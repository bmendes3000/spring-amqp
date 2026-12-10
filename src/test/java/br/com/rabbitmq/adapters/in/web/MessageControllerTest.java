package br.com.rabbitmq.adapters.in.web;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.client.RestTestClient;

import br.com.rabbitmq.adapters.in.web.dto.SendMessageRequest;
import br.com.rabbitmq.domain.ports.in.MessageUseCase;

/**
 * End-to-end tests for the message REST API, running against a real server
 * on a random port. The use case is mocked, so no broker interaction is
 * needed to test the web layer.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@ActiveProfiles("test")
class MessageControllerTest {

    @Autowired
    private RestTestClient client;

    @MockitoBean
    private MessageUseCase messageUseCase;

    @Test
    void sendReturnsMessageSentAndDelegatesToUseCase() {
        doNothing().when(messageUseCase).send(anyString(), anyString());

        String body = client.post()
                .uri("/send")
                .body(new SendMessageRequest("teste", "Test Message"))
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class)
                .returnResult()
                .getResponseBody();

        org.assertj.core.api.Assertions.assertThat(body).isEqualTo("message sent");
        verify(messageUseCase).send("teste", "Test Message");
    }

    @Test
    void sendWithInvalidBodyReturns400() {
        client.post()
                .uri("/send")
                .body(new SendMessageRequest("", ""))
                .exchange()
                .expectStatus().isBadRequest();
    }
}
