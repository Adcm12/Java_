# ☕ Práticas de Engenharia de Software e Java Corporativo

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot)
![Status](https://img.shields.io/badge/Status-Em_Andamento-blue?style=for-the-badge)

Repositório pessoal de estudos, laboratórios e projetos práticos focados em dominar **Java** e os fundamentos da **Engenharia de Software Corporativa** (da Programação Orientada a Objetos até APIs com Spring Boot e Sistemas Distribuídos).

---

## 🎯 Objetivo do Repositório

Documentar minha evolução técnica por meio de código limpo, exercícios resolvidos e projetos aplicados ao ambiente corporativo real, integrando teoria e prática em cada módulo.

---

## 🗺️ Roteiro de Estudos (Roadmap de Conteúdos)

| Módulo | Tema Principal | Status | Pasta                                                     |
| :--- | :--- | :---: |:----------------------------------------------------------|
| **01** | **Programação Orientada a Objetos (POO)** — Classes, 4 pilares, palavras reservadas, SOLID básico | 🔄 Em andamento | [`/01-POO`](./01-POO)                                     |
| **02** | **Coleções, Exceções e Java Moderno** — `List`, `Set`, `Map`, Streams, Lambdas, `Optional` | ⏳ Pendente | [`/02-colecoes-excecoes`](./02-colecoes-excecoes)         |
| **03** | **Banco de Dados Relacional e SQL** — Modelagem ER, Normalização (1FN–3FN), JOINs, ACID, JDBC | ⏳ Pendente | [`/03-banco-de-dados`](./03-banco-de-dados)               |
| **04** | **Arquitetura, UML e Padrões de Projeto** — Requisitos, UML, SOLID, GoF (Strategy, Factory, DAO, etc.) | ⏳ Pendente | [`/04-arquitetura-padroes`](./04-arquitetura-padroes)     |
| **05** | **Desenvolvimento Web e APIs com Spring Boot** — HTTP/REST, Arquitetura em 4 camadas, JPA, DTOs, Security | ⏳ Pendente | [`/05-spring-boot-apis`](./05-spring-boot-apis)           |
| **06** | **Sistemas Distribuídos e Microsserviços** — Concorrência, Docker, RabbitMQ, SAGA, CQRS, Observabilidade | ⏳ Pendente | [`/06-sistemas-distribuidos`](./06-sistemas-distribuidos) |
| **07** | **Projeto Integrador Final ("FastMarket")** — Plataforma End-to-End unindo todos os módulos | ⏳ Pendente | [`/07-projeto-fastmarket`](./07-projeto-fastmarket)       |

---

## 📁 Estrutura do Repositório

```text
praticas-java-engenharia/
├── 01-POO/
│   ├── README.md                  # Guia completo de POO, palavras-chave e tipos de classes
│   ├── exemplo-01-banco/          # Encapsulamento, abstract, protected, super
│   ├── exemplo-02-checkout/       # Interfaces, implements, default, polimorfismo
│   ├── exemplo-03-folha/          # Enum rico e membros static
│   ├── exemplo-04-carrinho/       # Composição, record e padrão Strategy
│   ├── exemplo-05-notificacoes/   # Sealed, permits, non-sealed e instanceof moderno
│   └── exercicios/                # Resolução dos exercícios práticos
├── 02-colecoes-excecoes/
├── 03-banco-de-dados/
├── 04-arquitetura-padroes/
├── 05-spring-boot-apis/
├── 06-sistemas-distribuidos/
├── 07-projeto-fastmarket/
└── README.md
```

---

## 🛠️ Requisitos e Ferramentas

* **JDK:** Java 17 ou superior (LTS recomendado: Java 21)
* **IDE:** IntelliJ IDEA ou Visual Studio Code (com *Extension Pack for Java*)
* **Gerenciador de Dependências:** Maven / Gradle
* **Ferramentas complementares:** Git, Docker, Postman, draw.io

---

## 🚀 Como Executar os Exercícios Localmente

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/seu-repositorio.git
   cd seu-repositorio
   ```
2. Abra a pasta do módulo desejado na sua IDE ou compile pelo terminal:
   ```bash
   javac NomeDaClasse.java
   java NomeDaClasse
   ```

---

## 📌 Convenções de Commits

Para manter um histórico limpo e profissional:
* `feat:` Novo exercício, exemplo ou projeto.
* `docs:` Atualizações nos arquivos `README.md` ou diagramas.
* `refactor:` Melhorias na estrutura do código aplicando POO/SOLID.
* `fix:` Correção de erros.