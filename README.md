# 📅 Agendador de Horários - API REST

Sistema de gerenciamento de agendamentos desenvolvido com **Java 21** e **Spring Boot**. A aplicação permite o controle completo de horários, serviços e clientes, incluindo validações inteligentes de disponibilidade.

---

## 🚀 Funcionalidades (Endpoints)

A API expõe os seguintes recursos para o gerenciamento:

| Método | Endpoint | Ação |
| :--- | :--- | :--- |
| `POST` | `/api/agendamentos` | **Salvar**: Cria um novo agendamento no sistema. |
| `GET` | `/api/agendamentos` | **Buscar por Dia**: Lista agendamentos usando `@RequestParam LocalDate data`. |
| `PUT` | `/api/agendamentos/{id}` | **Alterar**: Atualiza dados, validando disponibilidade se a data/serviço mudar. |
| `DELETE` | `/api/agendamentos/{id}` | **Deletar**: Remove um registro pelo ID. |

---

## 🛠️ Tecnologias e Dependências

* **Java 21** (LTS)
* **Spring Boot 4.x**
* **Spring Data JPA**: Para comunicação com o banco de dados.
* **H2 Database**: Banco de dados em memória para desenvolvimento rápido.
* **Maven**: Gerenciamento de build e dependências.

---

## 🏁 Como Executar o Projeto

Siga os passos abaixo para rodar a aplicação localmente:

### 1. Requisitos
Certifique-se de ter o **JDK 21** instalado e configurado no seu PATH.

### 2. Configuração do Banco de Dados (H2)
O projeto está configurado para rodar em memória. Após iniciar, você pode acessar o console do banco em:
- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:agendamentosdb`
- **User:** `sa` | **Password:** (vazio)

### 3. Build e Execução (Via Terminal)
Como o projeto não utiliza mais o Lombok, é importante realizar um `clean` para garantir a compilação dos Getters/Setters manuais:

```bash
# Limpar builds antigos e compilar o código
./mvnw clean compile

# Rodar a aplicação
./mvnw spring-boot:run