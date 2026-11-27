# Agendamento API: CRUD Java 2026 com Spring

API REST em Java 21 com Spring Boot 4.2 para gerenciamento de agendamentos. Permite registrar um horário para um cliente, consultar os agendamentos de um dia, alterar e cancelar. Projeto de portfólio com arquitetura em camadas.

> Desenvolvido a partir da videoaula **"CRUD Java 2026 com Spring – projeto para portfólio"**: [link do vídeo]

## Tecnologias

- Java 21
- Spring Boot 4.2
- Spring Web
- Spring Data JPA
- [H2 / PostgreSQL / MySQL]
- Maven
- Lombok

## Funcionalidades

- Criar um agendamento
- Listar os agendamentos de um dia
- Alterar um agendamento (identificado por cliente e data/hora)
- Cancelar um agendamento (identificado por cliente e data/hora)

## Arquitetura

- **Controller**: recebe as requisições HTTP (`AppointmentController`)
- **Service**: regras de negócio
- **Repository**: acesso ao banco com Spring Data JPA
- **Entity**: `Appointment`

## Endpoints

Base URL: `http://localhost:8080/appointment`

| Método | Rota                                              | Descrição                         | Resposta |
|--------|---------------------------------------------------|-----------------------------------|----------|
| POST   | `/appointment`                                    | Cria um agendamento               | 202      |
| GET    | `/appointment?data=AAAA-MM-DD`                    | Lista os agendamentos do dia      | 200      |
| PUT    | `/appointment?cliente=...&dataHoraAgendamento=...`| Altera um agendamento             | 202      |
| DELETE | `/appointment?cliente=...&dataHoraAgendamento=...`| Cancela um agendamento            | 204      |

### Exemplos

**Criar**
```http
POST /appointment
Content-Type: application/json

{
  "cliente": "Maria Silva",
  "dataHoraAgendamento": "2026-12-01T14:30:00"
  [, demais campos da entidade]
}
```

**Listar por dia**
```http
GET /appointment?data=2026-12-01
```

**Alterar**
```http
PUT /appointment?cliente=Maria Silva&dataHoraAgendamento=2026-12-01T14:30:00
Content-Type: application/json

{
  "cliente": "Maria Silva",
  "dataHoraAgendamento": "2026-12-02T10:00:00"
}
```

**Cancelar**
```http
DELETE /appointment?cliente=Maria Silva&dataHoraAgendamento=2026-12-01T14:30:00
```

> Formatos de data: `LocalDate` em `AAAA-MM-DD` e `LocalDateTime` em `AAAA-MM-DDTHH:mm:ss`.

## Como executar

### Pré-requisitos

- JDK 21
- Maven (ou o `mvnw` incluso)
- [Banco de dados, caso não use H2]

### Passos

```bash
git clone https://github.com/seu-usuario/seu-repositorio.git
cd seu-repositorio
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`. A API sobe em `http://localhost:8080`.

## Próximos passos

- [ ] Impedir dois agendamentos no mesmo horário
- [ ] Validação dos dados de entrada (Bean Validation)
- [ ] Tratamento global de exceções
- [ ] Testes automatizados
- [ ] Documentação com Swagger/OpenAPI
- [ ] Docker

## Autor

[Ryan Mauricio Batista Silva]
