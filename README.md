# Financial Management API

Uma API REST para gerenciamento financeiro pessoal desenvolvida com Spring Boot, permitindo o controle de transações e categorias de despesas e receitas.

## 🚀 Tecnologias Utilizadas

- **Java 24**
- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **PostgreSQL 15**
- **Lombok**
- **Docker & Docker Compose**
- **Maven**

## 📋 Funcionalidades

### Transações
- ✅ Listar todas as transações
- ✅ Buscar transação por ID
- ✅ Criar nova transação
- ✅ Excluir transação

### Categorias
- ✅ Listar todas as categorias
- ✅ Buscar categoria por ID
- ✅ Criar nova categoria
- ✅ Excluir categoria

## 🏗️ Estrutura do Projeto

```
src/main/java/com/gvp/financial/
├── controller/
│   ├── CategoryController.java
│   └── TransactionController.java
├── dto/
│   └── TransactionDTO.java
├── model/
│   ├── Category.java
│   └── Transaction.java
├── repository/
│   ├── CategoryRepository.java
│   └── TransactionRepository.java
├── service/
│   ├── CategoryService.java
│   └── TransactionService.java
└── FinancialApplication.java
```

## 🗄️ Modelo de Dados

### Transaction
- `id`: Identificador único (Long)
- `date`: Data da transação (LocalDate)
- `value`: Valor da transação (BigDecimal)
- `incomeOutcome`: Tipo da transação - true para receita, false para despesa (Boolean)
- `category`: Categoria da transação (Category)
- `description`: Descrição da transação (String)

### Category
- `id`: Identificador único (Long)
- `name`: Nome da categoria (String)
- `icon`: Ícone da categoria (String)
- `active`: Status ativo/inativo (Boolean)

## 🚀 Como Executar

### Pré-requisitos
- Java 24 ou superior
- Docker e Docker Compose
- Maven

### 1. Clone o repositório
```bash
git clone <url-do-repositorio>
cd financial
```

### 2. Inicie o banco de dados PostgreSQL
```bash
docker-compose up -d
```

### 3. Execute a aplicação
```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## 📡 Endpoints da API

### Transações

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/transactions` | Lista todas as transações |
| GET | `/api/transactions/{id}` | Busca transação por ID |
| POST | `/api/transactions` | Cria nova transação |
| DELETE | `/api/transactions/{id}` | Exclui transação |

### Categorias

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/categories` | Lista todas as categorias |
| GET | `/api/categories/{id}` | Busca categoria por ID |
| POST | `/api/categories` | Cria nova categoria |
| DELETE | `/api/categories/{id}` | Exclui categoria |

## 📝 Exemplos de Uso

### Criar uma categoria
```bash
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alimentação",
    "icon": "🍽️",
    "active": true
  }'
```

### Criar uma transação
```bash
curl -X POST http://localhost:8080/api/transactions \
  -H "Content-Type: application/json" \
  -d '{
    "date": "2024-01-15",
    "value": 150.50,
    "incomeOutcome": false,
    "categoryId": 1,
    "description": "Almoço no restaurante"
  }'
```

### Listar todas as transações
```bash
curl -X GET http://localhost:8080/api/transactions
```

## ⚙️ Configuração

### Banco de Dados
A aplicação está configurada para usar PostgreSQL com as seguintes configurações:

- **Host**: localhost:5432
- **Database**: expense_db
- **Username**: expense_user
- **Password**: expense_pass

### Propriedades da Aplicação
As configurações estão em `src/main/resources/application.properties`:

- `spring.jpa.hibernate.ddl-auto=update`: Atualiza automaticamente o schema do banco
- `spring.jpa.show-sql=true`: Exibe as queries SQL no console
- `spring.jpa.properties.hibernate.format_sql=true`: Formata as queries SQL

## 🧪 Testes

Para executar os testes:
```bash
./mvnw test
```

## 🐳 Docker

### Executar apenas o banco de dados
```bash
docker-compose up -d postgres
```

### Parar todos os serviços
```bash
docker-compose down
```

### Remover volumes (cuidado: apaga todos os dados)
```bash
docker-compose down -v
```

## 📦 Build

Para gerar o JAR executável:
```bash
./mvnw clean package
```

O arquivo JAR será gerado em: `target/financial-0.0.1-SNAPSHOT.jar`

## 🤝 Contribuição

1. Faça um fork do projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

## 👨‍💻 Autor

**GVP** - [Seu GitHub](https://github.com/seu-usuario)

---

⭐ Se este projeto te ajudou, considere dar uma estrela! 