
# Personal Finance

## Descrição

O Personal Finance é um sistema web desenvolvido para auxiliar pessoas no controle de suas finanças pessoais.

O sistema permitirá que cada usuário gerencie suas receitas, despesas, contas financeiras e metas, além de acompanhar sua evolução financeira por meio de uma interface simples, organizada e segura.

---

## Objetivo do Projeto

Desenvolver uma aplicação Full Stack utilizando Java como principal linguagem de programação, aplicando conceitos de Programação Orientada a Objetos (POO), Spring Boot, banco de dados relacionais, Git e boas práticas de desenvolvimento de software.

O projeto está sendo desenvolvido individualmente com o objetivo de aprofundar meus conhecimentos em desenvolvimento backend com Java, além de colocar em prática todas as etapas de construção de uma aplicação web completa, incluindo análise, modelagem, implementação, testes e documentação.

## Tecnologias ⚙️

**Backend:** Java 21, Spring Boot e Maven.

**Frontend:** React e TypeScript.

**Banco de dados:** MySQL, Spring Data JPA e Flyway.

**Segurança:** Spring Security.

**Testes:** JUnit e Mockito.

**Versionamento:** Git e GitHub.

**Infraestrutura (planejada):** Docker e GitHub Actions.

## Arquitetura 🏗️

O sistema adotará uma arquitetura monolítica modular, organizada por funcionalidades e com separação de responsabilidades em camadas.

O frontend e o backend serão independentes, comunicando-se por meio de uma API REST.

As decisões arquiteturais estão documentadas em [Arquitetura de Software](docs/07-arquitetura/arquitetura.md).

## Protótipos 🎨

### Login

![Login](docs/06-prototipos/01-login.png)

### Dashboard

![Dashboard](docs/06-prototipos/03-dashboard.png)

### Metas Financeiras

![Metas Financeiras](docs/06-prototipos/08-metas-financeiras.png)

## Status do Projeto 🚧
**Em desenvolvimento — cadastro de usuários e validação de credenciais implementados.**

A etapa inicial de planejamento e modelagem foi concluída, incluindo requisitos, regras de negócio, casos de uso, fluxogramas, MER, DER, protótipos e arquitetura inicial.

### Funcionalidades implementadas

- Cadastro de usuários por meio de API REST.
- Persistência dos usuários no MySQL.
- Armazenamento seguro de senhas com hash BCrypt.
- Validação de dados e verificação de contatos duplicados.
- Validação de credenciais por e-mail ou telefone utilizando Spring Data JPA e BCrypt.
- Tratamento de credenciais inválidas com exceção personalizada e retorno HTTP `401 Unauthorized`.
- Testes manuais da API utilizando Postman.


## Decisões técnicas
- **Hash de senhas:** optei por utilizar BCrypt para não armazenar senhas em texto puro, protegendo as credenciais dos usuários mesmo em caso de vazamento do banco de dados.

- **Busca de usuários:** optei por consultar o banco diretamente, evitando uma segunda consulta apenas para verificar se o usuário existe.

- **Tratamento de erros:** Adotei exceções específicas para diferenciar erros de validação, autenticação e conflitos de cadastro de falhas internas inesperadas.


### Próximas etapas

- Implementação da autenticação persistente por sessão ou token.
- Aprimoramento do tratamento de exceções.
- Desenvolvimento da interface de cadastro e login.
- Integração entre frontend e backend.
- Implementação de testes automatizados.

## Documentação 📚

A documentação do projeto está organizada nas seguintes seções:

- [Requisitos Funcionais](docs/01-requisitos-funcionais/01-requisitos-funcionais.md)
- [Requisitos Não Funcionais](docs/02-requisitos-nao-funcionais/02-requisitos-nao-funcionais.md)
- [Regras de Negócio](docs/03-regras-de-negocio/03-regras-de-negocio.md)
- [Casos de Uso](docs/04-casos-de-uso/)
- [Diagramas](docs/05-diagramas/)
- [Protótipos das Telas](docs/06-prototipos/)
- [Arquitetura de Software](docs/07-arquitetura/arquitetura.md)
