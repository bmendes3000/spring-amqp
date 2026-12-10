package br.com.rabbitmq.adapters.in.web.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request body for sending a message: the destination queue and the
 * message content.
 */
public record SendMessageRequest(
        @NotBlank String queue,
        @NotBlank String message) {
}
