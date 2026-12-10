# spring-amqp

Projeto de exemplo mostrando a integração entre Spring Boot, Spring AMQP e
RabbitMQ, com uma API REST simples para enviar mensagens e um consumidor
que escuta uma fila.

## O que faz

- `POST /send` com `{ "queue": "teste", "message": "Olá" }` envia a
  mensagem para a fila informada e responde `message sent`.
- Um consumidor escuta a fila `teste` e registra cada mensagem recebida.

## Stack

- Java 25
- Spring Boot 4.2.0 (Spring Framework 7.1, Spring AMQP)
- RabbitMQ 4 (via Docker)
- JUnit 5 + Mockito + RestTestClient
- Maven Wrapper

## Como rodar

Suba o RabbitMQ:

```bash
docker compose up -d
```

Rode a aplicação:

```bash
./mvnw spring-boot:run
```

Envie uma mensagem:

```bash
curl -X POST http://localhost:8080/send \
  -H 'Content-Type: application/json' \
  -d '{"queue": "teste", "message": "Olá, RabbitMQ!"}'
```

O painel de administração do RabbitMQ fica em
http://localhost:15672 (usuário e senha padrão `guest` em desenvolvimento).

## Configuração

A conexão com o RabbitMQ vem de variáveis de ambiente:

| Variável | Padrão | Descrição |
| --- | --- | --- |
| `RABBITMQ_HOST` | `localhost` | Host do broker |
| `RABBITMQ_PORT` | `5672` | Porta AMQP |
| `RABBITMQ_USERNAME` | `guest` | Usuário |
| `RABBITMQ_PASSWORD` | `guest` | Senha |
| `SPRING_PROFILES_ACTIVE` | — | `test` nos testes |

Nunca coloque credenciais reais em arquivos commitados; use variáveis de
ambiente.

## Testes

```bash
./mvnw -B verify
```

Os testes precisam de um RabbitMQ acessível (o CI sobe um serviço
`rabbitmq:4-management`). São 3 classes de teste:

- `MessageServiceTest` — teste unitário do serviço de domínio, sem Spring.
- `MessageControllerTest` — teste da API REST com `RestTestClient`.
- `RabbitMessagePublisherTest` — teste de integração com o broker real.

## Organização do código (arquitetura hexagonal)

```
src/main/java/br/com/rabbitmq/
├── SpringAmqpApplication.java
├── domain/
│   ├── model/          # Message (puro, sem anotações de framework)
│   ├── ports/in/       # MessageUseCase, ListenMessageUseCase
│   ├── ports/out/      # MessagePublisherPort
│   └── service/        # MessageService, ListenMessageService
├── adapters/
│   ├── in/web/         # MessageController, DTO, mapper
│   ├── in/amqp/        # MessageListenerAdapter (@RabbitListener)
│   └── out/amqp/       # RabbitMessagePublisher (RabbitTemplate)
└── infrastructure/
    └── config/         # RabbitConfig (fila + wiring dos beans)
```

Regras: o domínio não importa Spring, AMQP ou web; os adaptadores
dependem do domínio; a infraestrutura faz o wiring do Spring.

## CI

- `.github/workflows/ci.yml` — build e testes em todo push/PR para
  `master`, com JDK 25 e RabbitMQ 4.
- `.github/workflows/auto-pr.yml` — a cada push em `feature/*`, roda
  build e testes e, se passarem, cria automaticamente um PR para a
  `master`. O merge é sempre manual.

## Licença

MIT — veja o arquivo `LICENSE`.
