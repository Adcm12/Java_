# ☕ Práticas de Engenharia de Software e Java Corporativo

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot)
![Status](https://img.shields.io/badge/Status-Em_Andamento-blue?style=for-the-badge)

Repositório pessoal de estudos, laboratórios e projetos práticos focados em dominar **Java** e os fundamentos da **Engenharia de Software Corporativa** (da lógica e Programação Orientada a Objetos até APIs com Spring Boot e Sistemas Distribuídos).

---

## 🎯 Objetivo do Repositório

Documentar minha evolução técnica por meio de código limpo, exercícios resolvidos e projetos aplicados ao ambiente corporativo real, integrando teoria e prática em cada módulo.

---

## 🗺️ Roteiro de Estudos (Roadmap de Conteúdos)

| Módulo | Tema Principal | Status | Pasta |
| :--- | :--- | :---: | :--- |
| **01** | **Programação Orientada a Objetos (POO)** — Classes, 4 pilares, palavras reservadas, SOLID básico | 🔄 Em andamento | [`/01-POO`](./01-POO) |
| **02** | **Coleções, Exceções e Java Moderno** — `List`, `Set`, `Map`, Streams, Lambdas, `Optional` | ⏳ Pendente | [`/02-colecoes-excecoes`](./02-colecoes-excecoes) |
| **03** | **Banco de Dados Relacional e SQL** — Modelagem ER, Normalização (1FN–3FN), JOINs, ACID, JDBC | ⏳ Pendente | [`/03-banco-de-dados`](./03-banco-de-dados) |
| **04** | **Arquitetura, UML e Padrões de Projeto** — Requisitos, UML, SOLID, GoF (Strategy, Factory, DAO, etc.) | ⏳ Pendente | [`/04-arquitetura-padroes`](./04-arquitetura-padroes) |
| **05** | **Desenvolvimento Web e APIs com Spring Boot** — HTTP/REST, Arquitetura em 4 camadas, JPA, DTOs, Security | ⏳ Pendente | [`/05-spring-boot-apis`](./05-spring-boot-apis) |
| **06** | **Sistemas Distribuídos e Microsserviços** — Concorrência, Docker, RabbitMQ, SAGA, CQRS, Observabilidade | ⏳ Pendente | [`/06-sistemas-distribuidos`](./06-sistemas-distribuidos) |
| **07** | **Projeto Integrador Final ("FastMarket")** — Plataforma End-to-End unindo todos os módulos | ⏳ Pendente | [`/07-projeto-fastmarket`](./07-projeto-fastmarket) |

---

## 💻 Projetos Práticos (Java Core → APIs)

Os projetos **01 a 09** (Java Core em console) ficam centralizados na pasta [`/projetos-praticos`](./projetos-praticos), enquanto o projeto **10** (API REST completa com Spring Boot) possui um repositório independente para destaque no portfólio.

| # | Projeto | Principais Conceitos | Nível |   Status   | Pasta / Repositório |
| :-: | :--- | :--- | :---: |:----------:| :--- |
| **01** | **Calculadora de Console** | `Scanner`, métodos, `switch`, `do-while`, `try/catch` | Básico | ✅ Acabado  | [`/01-calculadora-console`](./projetos-praticos/01-calculadora-console) |
| **02** | **Adivinha o Número** | Arrays, `while`, `Math.random`, `String` | Básico | ⏳ Pendente | [`/02-adivinha-numero`](projetos-praticos/02-adivinha-numero.java) |
| **03** | **Agenda de Contatos** | POO, encapsulamento, `ArrayList`, `Optional`, `equals/hashCode` | Intermediário | ⏳ Pendente | [`/03-agenda-contatos`](./projetos-praticos/03-agenda-contatos) |
| **04** | **Mini Banco** | Herança, `abstract`, polimorfismo, `BigDecimal`, `record`, exceções | Avançado | ⏳ Pendente | [`/04-mini-banco`](./projetos-praticos/04-mini-banco) |
| **05** | **Mini Loja** | `enum` com dados, lambdas (Strategy), `Map`, `streams`, centavos (`long`) | Avançado | ⏳ Pendente | [`/05-mini-loja`](./projetos-praticos/05-mini-loja) |
| **06** | **Sistema de Biblioteca** | Herança, `abstract`, exceções próprias, `Map`/`List`, `streams` | Avançado | ⏳ Pendente | [`/06-sistema-biblioteca`](./projetos-praticos/06-sistema-biblioteca) |
| **07** | **Gestor Acadêmico de Notas** | `streams`, `groupingBy`, estatística básica, `Optional` | Avançado | ⏳ Pendente | [`/07-gestor-notas`](./projetos-praticos/07-gestor-notas) |
| **08** | **Jogo da Velha vs PC** | Matrizes, laços aninhados, interfaces, polimorfismo | Avançado | ⏳ Pendente | [`/08-jogo-da-velha`](./projetos-praticos/08-jogo-da-velha) |
| **09** | **Estacionamento Inteligente** | Herança, lambdas, validação de placa, Maven + JUnit | Experto | ⏳ Pendente | [`/09-estacionamento`](./projetos-praticos/09-estacionamento) |
| **10** | **API REST de Pedidos** | Spring Boot, JPA/Hibernate, PostgreSQL, JUnit + Mockito | Destaque | ⏳ Pendente | [🔗 Repositório Independente](https://github.com/seu-usuario/pedidos-api-spring-boot) |

---

## 📁 Estrutura do Repositório

```text
praticas-java-engenharia/
├── .gitignore
├── README.md
├── 01-POO/
│   ├── README.md                    # Guia completo de POO, palavras-chave e tipos de classes
│   ├── exemplo-01-banco/            # Encapsulamento, abstract, protected, super
│   ├── exemplo-02-checkout/         # Interfaces, implements, default, polimorfismo
│   ├── exemplo-03-folha/            # Enum rico e membros static
│   ├── exemplo-04-carrinho/         # Composição, record e padrão Strategy
│   ├── exemplo-05-notificacoes/     # Sealed, permits, non-sealed e instanceof moderno
│   └── exercicios/                  # Resolução dos exercícios práticos
├── 02-colecoes-excecoes/
├── 03-banco-de-dados/
├── 04-arquitetura-padroes/
├── 05-spring-boot-apis/
├── 06-sistemas-distribuidos/
├── 07-projeto-fastmarket/
└── projetos-praticos/               # Lista progressiva de projetos (Java Core)
    ├── README.md                    # Índice compacto dos projetos práticos
    ├── 01-calculadora-console/
    ├── 02-adivinha-numero/
    ├── 03-agenda-contatos/
    ├── 04-mini-banco/
    ├── 05-mini-loja/
    ├── 06-sistema-biblioteca/
    ├── 07-gestor-notas/
    ├── 08-jogo-da-velha/
    └── 09-estacionamento/           # Projeto estruturado com Maven e testes JUnit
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
2. Para **projetos Java simples** (módulos e projetos 01 a 08), abra a pasta desejada na sua IDE ou compile pelo terminal:
   ```bash
   javac NomeDaClasse.java
   java NomeDaClasse
   ```
3. Para **projetos com Maven** (como `09-estacionamento` e APIs Spring Boot), execute via terminal:
   ```bash
   mvn test
   ```

---

## 📌 Convenções de Commits

Para manter um histórico limpo e profissional:
* `feat:` Novo exercício, exemplo ou projeto.
* `docs:` Atualizações nos arquivos `README.md` ou diagramas.
* `refactor:` Melhorias na estrutura do código aplicando POO/SOLID.
* `test:` Adição ou atualização de testes automatizados (JUnit/Mockito).
* `fix:` Correção de erros.