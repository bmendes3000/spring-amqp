package br.com.rabbitmq.domain.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import br.com.rabbitmq.domain.ports.in.ListenMessageUseCase;

/**
 * Domain service for consuming messages.
 */
public class ListenMessageService implements ListenMessageUseCase {

    private static final Logger log = LoggerFactory.getLogger(ListenMessageService.class);

    @Override
    public void onMessage(String data) {
        log.info("[x] Consumed '{}'", data);
    }
}
