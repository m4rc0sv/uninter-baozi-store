# 📋 Documentação do Projeto - Baozi Store

**Versão:** 1.0  
**Data:** 28 de Junho de 2026  
**Tecnologia:** Spring Boot 4.1.0 + Spring Data JPA + MySQL

---

## 📌 Sobre o Projeto

A **Baozi Store** é uma pequena loja especializada na venda de pães chineses (baozi). Este sistema foi desenvolvido para gerenciar **clientes**, **produtos** e **pedidos**, proporcionando melhor organização e controle das operações da loja.

---

## 🗃️ Entidades

### 1. ClienteModel
- Representa os clientes da loja.

**Campos:**
- `id` (Long) – Identificador único (Auto-incremento)
- `nome` (String) – Nome do cliente
- `clienteDesde` (LocalDateTime) – Data de cadastro
- `createdAt` (LocalDateTime) – Data de criação do registro
- `updatedAt` (LocalDateTime) – Data da última atualização

### 2. ProdutoModel
- Representa os produtos vendidos.

**Campos:**
- `id` (Long) – Identificador único
- `nome` (String) – Nome do produto
- `preco` (BigDecimal) – Preço unitário
- `estoque` (Boolean) – Disponibilidade em estoque
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)

### 3. PedidoModel
- Representa os pedidos realizados.

**Campos:**
- `id` (Long) – Identificador único
- `cliente` (ClienteModel) – Cliente que realizou o pedido
- `produto` (ProdutoModel) – Produto solicitado
- `quantidade` (Integer) – Quantidade do produto
- `createdAt` (LocalDateTime)
- `updatedAt` (LocalDateTime)

---

## 🌐 Endpoints da API

**Base URL:** `http://localhost:8080`

### **Cliente**

| Método   | Endpoint             | Descrição                     |
|----------|----------------------|-------------------------------|
| POST     | `/cliente`           | Cadastrar novo cliente        |
| GET      | `/cliente`           | Listar todos os clientes      |
| GET      | `/cliente/{id}`      | Buscar cliente por ID         |
| DELETE   | `/cliente/{id}`      | Excluir cliente               |

### **Produto**

| Método   | Endpoint             | Descrição                     |
|----------|----------------------|-------------------------------|
| POST     | `/produto`           | Cadastrar novo produto        |
| GET      | `/produto`           | Listar todos os produtos      |
| GET      | `/produto/{id}`      | Buscar produto por ID         |
| DELETE   | `/produto/{id}`      | Excluir produto               |

### **Pedido**

| Método   | Endpoint             | Descrição                          |
|----------|----------------------|------------------------------------|
| POST     | `/pedido`            | Realizar um novo pedido            |
| GET      | `/pedido`            | Listar todos os pedidos            |
| GET      | `/pedido/{id}`       | Buscar pedido por ID               |
| DELETE   | `/pedido/{id}`       | Excluir pedido                     |

**Observação:** O endpoint de criação de pedido retorna um `PedidoDTO` contendo nomes do cliente e produto para melhor legibilidade.

---

## 📂 Estrutura de Pastas Principais
src/main/java/baozi/store/trabalho/
├── controller/
│   ├── ClienteController.java
│   ├── ProdutoController.java
│   └── PedidoController.java
├── model/
│   ├── ClienteModel.java
│   ├── ProdutoModel.java
│   └── PedidoModel.java
├── repository/
│   ├── ClienteRepository.java
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
├── controller/dto/
│   └── PedidoDTO.java
└── TrabalhoApplication.java

## 🧪 Exemplos de Requisições

### **Cliente**
- **Criar Cliente**: `POST /cliente`
  ```json
  {
    "nome": "Marcos Vinicius"
  }
  ```

### **Produto**
- **Criar Produto**: `POST /produto`
  ```json
  {
    "nome": "Bao de Carne de Porco",
    "preco": 8.50,
    "estoque": true
  }
  ```

### **Pedido**
- **Criar Pedido**: `POST /pedido`
  ```json
  {
    "cliente": { "id": 1 },
    "produto": { "id": 1 },
    "quantidade": 15
  }
  ```

## ⚙️ application.properties
```yaml
spring.application.name=trabalho

spring.datasource.url=jdbc:mysql://localhost:3306/baozi_store?serverTimezone=UTC&useSSL=false

spring.datasource.username=root
spring.datasource.password=

spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```