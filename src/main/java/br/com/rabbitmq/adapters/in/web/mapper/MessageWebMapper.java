package br.com.rabbitmq.adapters.in.web.mapper;

import br.com.rabbitmq.adapters.in.web.dto.SendMessageRequest;
import br.com.rabbitmq.domain.model.Message;

/**
 * Maps web DTOs to domain objects.
 */
public final class MessageWebMapper {

    private MessageWebMapper() {
    }

    public static Message toDomain(SendMessageRequest request) {
        return new Message(request.queue(), request.message());
    }
}
