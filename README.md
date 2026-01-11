# 🛒 E-Commerce Microservices Application

A comprehensive, cloud-native e-commerce platform built with **Spring Boot 3.5**, **Spring Cloud 2025**, **Angular 20**, and integrated with **AI-powered chatbot** capabilities using the Model Context Protocol (MCP).

---

## 📋 Table of Contents

- [Overview](#overview)
- [Architecture](#architecture)
- [Technology Stack](#technology-stack)
- [Microservices](#microservices)
- [Project Structure](#project-structure)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Service Ports](#service-ports)
- [API Endpoints](#api-endpoints)
- [Kafka Topics](#kafka-topics)
- [Security](#security)
- [Frontend Application](#frontend-application)
- [AI Chatbot Integration](#ai-chatbot-integration)
- [Configuration](#configuration)
- [Contributing](#contributing)
- [License](#license)

---

## 🌐 Overview

This project is a **distributed e-commerce system** designed with microservices architecture principles. It demonstrates:

- **Service Discovery** with Netflix Eureka
- **Centralized Configuration** with Spring Cloud Config
- **API Gateway** with Spring Cloud Gateway
- **Event-Driven Communication** with Apache Kafka
- **OAuth2/OpenID Connect Security** with Keycloak
- **AI-Powered Chatbot** using MCP (Model Context Protocol) and OpenAI GPT-4

---

## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────────────────┐
│                              FRONTEND LAYER                                  │
│                         ┌───────────────────────┐                           │
│                         │   Angular 20 Web App  │                           │
│                         │     (Port: 4200)      │                           │
│                         └───────────┬───────────┘                           │
└─────────────────────────────────────┼───────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                              GATEWAY LAYER                                   │
│                         ┌───────────────────────┐                           │
│                         │   Spring Cloud Gateway │                          │
│                         │     (Port: 8888)       │                          │
│                         └───────────┬───────────┘                           │
└─────────────────────────────────────┼───────────────────────────────────────┘
                                      │
          ┌───────────────────────────┼───────────────────────────┐
          ▼                           ▼                           ▼
┌───────────────────┐       ┌───────────────────┐       ┌───────────────────┐
│ Inventory Service │       │ Customer Service  │       │  Billing Service  │
│    (Port: 8081)   │       │    (Port: 8082)   │       │    (Port: 8083)   │
│    ┌─────────┐    │       │    ┌─────────┐    │       │    ┌─────────┐    │
│    │   H2   │    │       │    │   H2   │    │       │    │   H2   │    │
│    └─────────┘    │       │    └─────────┘    │       │    └─────────┘    │
└─────────┬─────────┘       └─────────┬─────────┘       └─────────┬─────────┘
          │                           │                           │
          └───────────────────────────┼───────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                           MESSAGING LAYER                                    │
│                    ┌─────────────────────────────┐                          │
│                    │      Apache Kafka           │                          │
│                    │  (Port: 9092 / 29092)       │                          │
│                    └─────────────────────────────┘                          │
└─────────────────────────────────────────────────────────────────────────────┘
                                      │
                                      ▼
┌─────────────────────────────────────────────────────────────────────────────┐
│                           AI/CHATBOT LAYER                                   │
│   ┌───────────────────────┐           ┌───────────────────────┐             │
│   │   Chatbot Service     │◄──────────│     MCP Server        │             │
│   │    (Port: 8087)       │           │    (Port: 8989)       │             │
│   │   [OpenAI GPT-4o]     │           │   [Tool Registry]     │             │
│   └───────────────────────┘           └───────────────────────┘             │
└─────────────────────────────────────────────────────────────────────────────┘
                                      │
┌─────────────────────────────────────┼───────────────────────────────────────┐
│                        INFRASTRUCTURE LAYER                                  │
│   ┌───────────────────────┐           ┌───────────────────────┐             │
│   │   Discovery Service   │           │    Config Service     │             │
│   │   (Eureka: 8761)      │           │    (Port: 9999)       │             │
│   └───────────────────────┘           └───────────────────────┘             │
│                                                                             │
│   ┌───────────────────────┐           ┌───────────────────────┐             │
│   │       Keycloak        │           │    PostgreSQL         │             │
│   │    (Port: 8080)       │           │  (Keycloak DB)        │             │
│   └───────────────────────┘           └───────────────────────┘             │
└─────────────────────────────────────────────────────────────────────────────┘
```

---

## 🛠️ Technology Stack

### Backend

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Programming Language |
| Spring Boot | 3.5.7 | Application Framework |
| Spring Cloud | 2025.0.0 | Microservices Infrastructure |
| Spring Data JPA | - | Data Persistence |
| Spring Security | - | Security Framework |
| Spring AI | 1.1.0 | AI/ML Integration |
| Netflix Eureka | - | Service Discovery |
| Spring Cloud Config | - | Centralized Configuration |
| Spring Cloud Gateway | - | API Gateway |
| Apache Kafka | 7.5.0 | Event Streaming |
| Keycloak | 23.0 | Identity & Access Management |
| H2 Database | - | In-Memory Database |
| Lombok | - | Boilerplate Reduction |
| OpenFeign | - | Declarative REST Client |

### Frontend

| Technology | Version | Purpose |
|------------|---------|---------|
| Angular | 20.3.0 | Frontend Framework |
| TypeScript | 5.9.2 | Programming Language |
| Bootstrap | 5.3.8 | UI Framework |
| Bootstrap Icons | 1.13.1 | Icon Library |
| RxJS | 7.8.0 | Reactive Extensions |

### DevOps & Infrastructure

| Technology | Purpose |
|------------|---------|
| Docker | Containerization |
| Docker Compose | Multi-Container Orchestration |
| Maven | Build & Dependency Management |

---

## 🔧 Microservices

### 1. Discovery Service (Eureka Server)
**Port: 8761**

The service registry that enables service discovery. All microservices register themselves here.

```
📁 discovery-service/
└── Provides service registration and discovery
```

### 2. Config Service
**Port: 9999**

Centralized configuration management using Spring Cloud Config, backed by a Git repository.

```
📁 config-service/
└── Configuration repository: https://github.com/WalidBahad/config-ecom-app
```

### 3. Gateway Service
**Port: 8888**

API Gateway that handles routing, load balancing, and security for all incoming requests.

- **CORS Configuration**: Allows requests from `http://localhost:4200`
- **OAuth2 Integration**: Secured with Keycloak

### 4. Inventory Service
**Port: 8081**

Manages product catalog and inventory levels.

**Entities:**
- `Product`: id, name, price, quantity

**Features:**
- Product CRUD operations
- Kafka producer for product events
- OAuth2 resource server protection

### 5. Customer Service
**Port: 8082**

Handles customer data and operations.

**Entities:**
- `Customer`: id, name, email

**Features:**
- Customer CRUD operations
- Kafka producer for customer events
- OAuth2 resource server protection

### 6. Billing Service
**Port: 8083**

Manages billing and order processing.

**Entities:**
- `Bill`: id, billingDate, productItems, customerId
- `ProductItem`: id, quantity, price, productId, bill

**Features:**
- Bill creation and management
- Feign clients for customer and product data
- Kafka producer for billing events
- Total revenue calculation

### 7. Chatbot Service
**Port: 8087**

AI-powered chatbot using OpenAI GPT-4o model.

**Features:**
- Natural language processing
- Telegram bot integration
- MCP client for tool consumption

### 8. MCP Server (Model Context Protocol)
**Port: 8989**

Exposes microservice data as consumable tools for the AI chatbot.

**Available Tools:**
| Tool | Description |
|------|-------------|
| `getAllProducts` | Retrieve all products |
| `getProductById` | Get product by ID |
| `searchProducts` | Search products by name |
| `getLowStockProducts` | Find products below stock threshold |
| `getAllCustomers` | Retrieve all customers |
| `getCustomerById` | Get customer by ID |
| `searchCustomersByName` | Search customers by name |
| `searchCustomersByEmail` | Search customers by email |
| `getAllBills` | Retrieve all bills |
| `getBillById` | Get bill by ID |
| `getBillsByCustomer` | Get bills for a customer |
| `getTotalRevenue` | Calculate total revenue |

---

## 📁 Project Structure

```
ecom-app/
├── 📂 billing-service/          # Billing microservice
│   └── src/main/java/com/bahad/billingservice/
│       ├── config/              # Security & app configuration
│       ├── dto/                 # Data Transfer Objects
│       ├── entities/            # JPA entities (Bill, ProductItem)
│       ├── feign/               # Feign clients
│       ├── kafka/               # Kafka producers
│       ├── model/               # Domain models
│       ├── repository/          # JPA repositories
│       ├── service/             # Business logic
│       └── web/                 # REST controllers
│
├── 📂 chatbot-service/          # AI Chatbot service
│   ├── src/                     # Main chatbot application
│   │   └── main/java/com/bahad/chatbotservice/
│   │       ├── agents/          # AI agents
│   │       ├── telegram/        # Telegram bot integration
│   │       └── web/             # Web controllers
│   └── mcp-server/              # MCP Server submodule
│       └── src/main/java/com/bahad/mcpserver/
│           ├── dto/             # MCP DTOs
│           ├── feign/           # Feign clients
│           └── tools/           # MCP tool definitions
│
├── 📂 config-service/           # Spring Cloud Config Server
│
├── 📂 customer-service/         # Customer microservice
│   └── src/main/java/com/bahad/customerservice/
│       ├── config/              # Configuration classes
│       ├── dto/                 # Data Transfer Objects
│       ├── entities/            # JPA entities
│       ├── kafka/               # Kafka producers
│       ├── repository/          # JPA repositories
│       └── service/             # Business logic
│
├── 📂 discovery-service/        # Eureka Discovery Server
│
├── 📂 ecom-web-app/             # Angular Frontend
│   └── src/app/
│       ├── auth/                # Authentication service
│       ├── billing/             # Billing components
│       ├── billing-details/     # Bill detail views
│       ├── customers/           # Customer components
│       ├── login/               # Login page
│       ├── products/            # Product components
│       └── register/            # Registration page
│
├── 📂 gateway-service/          # Spring Cloud Gateway
│   └── src/main/java/com/bahad/gatewayservice/
│       └── config/              # Gateway configuration
│
├── 📂 inventory-service/        # Inventory microservice
│   └── src/main/java/com/bahad/inventoryservice/
│       ├── config/              # Configuration classes
│       ├── dto/                 # Data Transfer Objects
│       ├── entities/            # JPA entities
│       ├── kafka/               # Kafka producers
│       ├── repository/          # JPA repositories
│       └── service/             # Business logic
│
├── 📄 docker-compose.yml        # Docker compose configuration
├── 📄 pom.xml                   # Parent POM file
└── 📄 README.md                 # This file
```

---

## 📋 Prerequisites

Before running this application, ensure you have:

- **Java 17** or higher
- **Maven 3.8+**
- **Node.js 18+** and **npm**
- **Docker** and **Docker Compose**
- **Git**

---

## 🚀 Getting Started

### Step 1: Clone the Repository

```bash
git clone https://github.com/WalidBahad/e-commerce-microservice-full.git
cd ecom-app
```

### Step 2: Start Infrastructure Services

Start Kafka, Zookeeper, and Keycloak using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- **Zookeeper** on port `2181`
- **Kafka** on ports `9092` (host) and `29092` (internal)
- **PostgreSQL** (for Keycloak) with persistent storage
- **Keycloak** on port `8080`

### Step 3: Configure Keycloak

1. Access Keycloak Admin Console: `http://localhost:8080`
2. Login with credentials: `admin` / `admin`
3. Create a new realm named `ecom`
4. Create a client named `ecom-app`:
   - Client Protocol: `openid-connect`
   - Access Type: `confidential`
   - Valid Redirect URIs: `http://localhost:4200/*`, `http://localhost:8888/*`
5. Note the client secret and update environment variables if needed

### Step 4: Start Backend Services

Start services in the following order:

```bash
# 1. Discovery Service
cd discovery-service
mvn spring-boot:run

# 2. Config Service
cd ../config-service
mvn spring-boot:run

# 3. Gateway Service
cd ../gateway-service
mvn spring-boot:run

# 4. Business Services (can run in parallel)
cd ../inventory-service
mvn spring-boot:run

cd ../customer-service
mvn spring-boot:run

cd ../billing-service
mvn spring-boot:run

# 5. Chatbot Services (optional)
cd ../chatbot-service/mcp-server
mvn spring-boot:run

cd ../
mvn spring-boot:run
```

### Step 5: Start Frontend Application

```bash
cd ecom-web-app
npm install
npm start
```

Access the application at `http://localhost:4200`

---

## 🔌 Service Ports

| Service | Port | Description |
|---------|------|-------------|
| Eureka Discovery | 8761 | Service Registry Dashboard |
| Config Server | 9999 | Configuration Server |
| API Gateway | 8888 | Main API Entry Point |
| Inventory Service | 8081 | Product Management |
| Customer Service | 8082 | Customer Management |
| Billing Service | 8083 | Billing & Orders |
| Chatbot Service | 8087 | AI Chatbot |
| MCP Server | 8989 | MCP Tool Registry |
| Keycloak | 8080 | Identity Provider |
| Kafka | 9092 | Message Broker |
| Angular App | 4200 | Frontend Application |

---

## 🔗 API Endpoints

### Gateway Routes

All services are accessible through the gateway at `http://localhost:8888`:

| Endpoint | Service | Description |
|----------|---------|-------------|
| `/api/products/**` | Inventory Service | Product operations |
| `/api/customers/**` | Customer Service | Customer operations |
| `/api/bills/**` | Billing Service | Billing operations |

### H2 Database Consoles

Each service exposes an H2 console for database inspection:

- Inventory: `http://localhost:8081/h2-console`
- Customer: `http://localhost:8082/h2-console`
- Billing: `http://localhost:8083/h2-console`

---

## 📨 Kafka Topics

| Topic | Producer | Description |
|-------|----------|-------------|
| `customer-topic` | Customer Service | Customer data events |
| `product-topic` | Inventory Service | Product data events |
| `bill-topic` | Billing Service | Billing events |

---

## 🔐 Security

### OAuth2/OpenID Connect

The application uses **Keycloak** as the identity provider:

- **Realm**: `ecom`
- **Client ID**: `ecom-app`
- **Token Endpoint**: `http://localhost:8080/realms/ecom/protocol/openid-connect/token`
- **Authorization Flow**: Authorization Code with PKCE

### Resource Server Configuration

All microservices are configured as OAuth2 resource servers, validating JWT tokens issued by Keycloak:

```properties
spring.security.oauth2.resourceserver.jwt.issuer-uri=http://localhost:8080/realms/ecom
```

---

## 🎨 Frontend Application

The Angular frontend provides:

- **Authentication**: Login and Registration pages integrated with Keycloak
- **Products**: Browse and manage product catalog
- **Customers**: Customer management interface
- **Billing**: Create and view bills
- **Responsive Design**: Built with Bootstrap 5

### Key Components

| Module | Description |
|--------|-------------|
| `AuthService` | Handles OAuth2 authentication flow |
| `ProductsComponent` | Product listing and management |
| `CustomersComponent` | Customer listing and management |
| `BillingComponent` | Bill creation and management |
| `BillingDetailsComponent` | Detailed bill view |

---

## 🤖 AI Chatbot Integration

### Architecture

The chatbot system consists of two components:

1. **MCP Server** (Port 8989): Exposes microservice data as tools
2. **Chatbot Service** (Port 8087): Consumes MCP tools and interacts with OpenAI

### Configuration

```properties
# OpenAI Configuration
spring.ai.openai.api-key=YOUR_API_KEY
spring.ai.openai.chat.options.model=gpt-4o

# MCP Client Configuration
spring.ai.mcp.client.streamable-http.connections.mcprh.url=http://localhost:8989/mcp

# Telegram Bot (Optional)
telegram.api.key=YOUR_TELEGRAM_BOT_TOKEN
```

### Capabilities

The AI chatbot can:
- Query product inventory
- Lookup customer information
- Retrieve billing data
- Calculate revenue metrics
- Answer natural language questions about the e-commerce system

---

## ⚙️ Configuration

### Centralized Configuration

Configuration is managed via Spring Cloud Config, with a Git-backed repository:

```
https://github.com/WalidBahad/config-ecom-app
```

### Environment Variables

| Variable | Default | Description |
|----------|---------|-------------|
| `KEYCLOAK_CLIENT_SECRET` | - | Keycloak client secret |
| `SPRING_AI_OPENAI_API_KEY` | - | OpenAI API key |
| `TELEGRAM_API_KEY` | - | Telegram bot token |

---

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

---

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 👨‍💻 Author

**Walid Bahad**

- GitHub: [@WalidBahad](https://github.com/WalidBahad)

---

<p align="center">
  Made with ❤️ using Spring Boot, Angular, and AI
</p>
