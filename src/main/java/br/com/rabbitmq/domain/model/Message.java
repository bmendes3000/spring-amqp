package br.com.rabbitmq.domain.model;

/**
 * A message to be sent to a queue. Pure domain model, no framework
 * annotations.
 */
public record Message(String queue, String content) {
}
