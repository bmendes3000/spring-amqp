package br.com.rabbitmq.adapters.in.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import br.com.rabbitmq.adapters.in.web.dto.SendMessageRequest;
import br.com.rabbitmq.adapters.in.web.mapper.MessageWebMapper;
import br.com.rabbitmq.domain.model.Message;
import br.com.rabbitmq.domain.ports.in.MessageUseCase;
import jakarta.validation.Valid;

/**
 * REST adapter: sends messages to a queue.
 */
@RestController
public class MessageController {

    private final MessageUseCase messageUseCase;

    public MessageController(MessageUseCase messageUseCase) {
        this.messageUseCase = messageUseCase;
    }

    @PostMapping("/send")
    public ResponseEntity<String> send(@Valid @RequestBody SendMessageRequest request) {
        Message message = MessageWebMapper.toDomain(request);
        messageUseCase.send(message.queue(), message.content());
        return ResponseEntity.ok("message sent");
    }
}
