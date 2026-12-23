<div align="center">

# ☁️ SpringBootAws

**API REST em Java + Spring Boot integrada ao Amazon DynamoDB, rodando 100% local com LocalStack.**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Spring Security](https://img.shields.io/badge/Spring_Security-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)
![DynamoDB](https://img.shields.io/badge/Amazon_DynamoDB-4053D6?style=for-the-badge&logo=amazondynamodb&logoColor=white)
![LocalStack](https://img.shields.io/badge/LocalStack-000000?style=for-the-badge&logo=localstack&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

</div>

---

## 🎯 Sobre o projeto

Projeto de estudo criado do zero para **aprender serviços AWS na prática**, sem gastar nada e sem depender de uma conta na nuvem. Toda a infraestrutura roda localmente com o [LocalStack](https://www.localstack.cloud/), gerenciado pela CLI **`lstk`**.

A aplicação é um CRUD de usuários que persiste os dados no **DynamoDB**, seguindo uma arquitetura em camadas e boas práticas de segurança e validação.

> 💡 **Por que LocalStack?** Dá para experimentar AWS com o mesmo SDK e os mesmos comandos que seriam usados na nuvem real, trocando apenas o endpoint.

---

## ✨ Destaques técnicos

- 🧱 **Arquitetura em camadas:** Controller → Service → Repository, com separação clara de responsabilidades
- 📦 **DTOs com `record`:** o contrato da API é independente do modelo salvo no banco
- 🔐 **Senha com BCrypt:** nunca é salva em texto puro e nunca é devolvida nas respostas
- ✅ **Bean Validation:** entrada validada com `@NotBlank`, `@Email` e `@Size`
- 🗄️ **DynamoDB Enhanced Client** (AWS SDK for Java v2) com mapeamento por anotações
- ⚙️ **Configuração externalizada:** endpoint e região no `application.properties`
- 🐳 **Infraestrutura local** com LocalStack e `lstk`, sem custo e sem credenciais reais

---

## 🏗️ Arquitetura

```mermaid
flowchart LR
    A[Cliente HTTP] --> B[Controller]
    B -->|DTO| C[Service]
    C -->|Model| D[Repository]
    D --> E[DynamoDB Enhanced Client]
    E --> F[(DynamoDB<br/>LocalStack :4566)]
```

### Estrutura de pacotes

```
br.com.aws.SpringBootAws
├── config        # DynamoDbConfig, SecurityConfig
├── controller    # Rotas HTTP
├── dto           # UsuarioRequest / UsuarioResponse
├── exception     # Exceções de domínio
├── model         # Usuario (@DynamoDbBean)
├── repository    # Acesso ao DynamoDB
├── service       # Regras de negócio
└── SpringBootAwsApplication
```

---

## 🛠️ Tecnologias

| Categoria | Tecnologia |
|---|---|
| Linguagem | Java |
| Framework | Spring Boot (Web, Security, Validation) |
| Banco de dados | Amazon DynamoDB |
| SDK | AWS SDK for Java v2 (DynamoDB Enhanced Client) |
| Ambiente AWS local | LocalStack + `lstk` |
| Build | Maven |
| Containers | Docker |

---

## 🚀 Como rodar

### Pré-requisitos

- Java e Maven instalados
- Docker em execução
- Conta no LocalStack (o `lstk` guia a autenticação)
- `lstk` instalado:

```bash
# Homebrew (macOS / Linux)
brew install localstack/tap/lstk

# ou via npm (inclusive Windows)
npm install -g @localstack/lstk
```

### Passo a passo

**1. Clone o repositório**

```bash
git clone https://github.com/matheusCMSampaio/SpringBootAws.git
cd SpringBootAws
```

**2. Suba o LocalStack**

```bash
lstk
```

**3. Crie a tabela no DynamoDB local**

```bash
lstk aws dynamodb create-table --table-name Usuarios --attribute-definitions AttributeName=id,AttributeType=S --key-schema AttributeName=id,KeyType=HASH --billing-mode PAY_PER_REQUEST
```

Confira que ela foi criada:

```bash
lstk aws dynamodb list-tables
```

**4. Rode a aplicação**

```bash
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

---

## 📡 Endpoints

| Método | Rota | Descrição | Status |
|---|---|---|---|
| `POST` | `/usuarios` | Cria um usuário | `201 Created` |
| `GET` | `/usuarios` | Lista todos os usuários | `200 OK` |
| `GET` | `/usuarios/{id}` | Busca um usuário por id | `200 OK` / `404 Not Found` |

### Exemplo de requisição

```bash
curl -X POST http://localhost:8080/usuarios \
  -H "Content-Type: application/json" \
  -d '{"nome":"Matheus","email":"matheus@email.com","senha":"123456"}'
```

### Exemplo de resposta

```json
{
  "id": "b7c1e0a2-5f3d-4c1b-9a38-2f6d0e1c7a11",
  "nome": "Matheus",
  "email": "matheus@email.com"
}
```

> 🔒 A senha **não** aparece na resposta. No banco ela fica salva como hash BCrypt (`$2a$...`).

### Conferindo direto no DynamoDB

```bash
lstk aws dynamodb scan --table-name Usuarios
```

### Validações

Requisições inválidas retornam `400 Bad Request`:

| Campo | Regra |
|---|---|
| `nome` | Obrigatório |
| `email` | Obrigatório e com formato válido |
| `senha` | Obrigatória, mínimo de 6 caracteres |

---

## 🧠 O que estou aprendendo com este projeto

- Como o **LocalStack** emula serviços AWS e como apontar o SDK para ele
- Modelagem de itens e **chave de partição** no DynamoDB
- Uso do **DynamoDB Enhanced Client** com anotações
- Separação de **DTO vs. Model** e por que isso importa
- Boas práticas de segurança: hash de senha e dados sensíveis fora das respostas
- Uso da CLI **`lstk`** para gerenciar o ambiente e rodar comandos AWS

---

## 🗺️ Roadmap

- [x] CRUD parcial de usuários (create e leitura)
- [x] Integração com DynamoDB via LocalStack
- [x] Validação de entrada e senha com BCrypt
- [ ] `PUT /usuarios/{id}` e `DELETE /usuarios/{id}`
- [ ] Tratamento global de erros com `@RestControllerAdvice`
- [ ] Autenticação com JWT
- [ ] Upload de arquivos com **Amazon S3**
- [ ] Mensageria com **Amazon SQS**
- [ ] Função **AWS Lambda**
- [ ] Testes de integração com Testcontainers + LocalStack
- [ ] Docker Compose para subir tudo com um comando
- [ ] Pipeline de CI

---

## 👨‍💻 Autor

**Matheus Sampaio**
Desenvolvedor back-end Java | Spring Boot

[![GitHub](https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/matheusCMSampaio)
[![LinkedIn](https://img.shields.io/badge/LinkedIn-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white)](https://www.linkedin.com/in/SEU-PERFIL/)

---

<div align="center">

⭐ Se este projeto te ajudou ou te inspirou, deixe uma estrela no repositório!

</div>
