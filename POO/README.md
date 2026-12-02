# 🧱 Módulo 01: Programação Orientada a Objetos (POO) em Java

Esta pasta reúne minhas práticas, exemplos comentados e exercícios de **Programação Orientada a Objetos (POO)** em Java, dos fundamentos até as boas práticas adotadas no mercado corporativo.

---

## 1. O que é POO?

A **Programação Orientada a Objetos** organiza o software em torno de **objetos** que representam entidades do mundo real (como `ContaBancaria`, `Produto`, `Pedido` ou `Funcionario`). Cada objeto agrupa:

* **Estado (Atributos):** Os dados que definem o objeto.
* **Comportamento (Métodos):** As operações autorizadas que manipulam esses dados com segurança.

### Classe, Objeto e Memória (Stack vs. Heap)

* **Classe:** É o molde ou projeto que define atributos e métodos.
* **Objeto (Instância):** É o exemplar concreto criado na memória RAM usando `new`.
* **Stack (Pilha):** Armazena variáveis locais, parâmetros e as *referências* para os objetos.
* **Heap (Monte):** Armazena os objetos reais. Quando um objeto não possui mais referências, o **Garbage Collector (GC)** libera a memória automaticamente.
* **Construtor e Invariantes:** O construtor inicializa o objeto e deve impedir que ele nasça em um estado inválido (ex.: saldo ou preço negativo).

---

## 2. Os Quatro Pilares da POO

| Pilar | Definição | Aplicação Corporativa |
| :--- | :--- | :--- |
| **Abstração** | Modelar apenas os atributos e comportamentos essenciais para o problema, ignorando detalhes irrelevantes. | Reduz a complexidade do código e mantém o foco no domínio do negócio. |
| **Encapsulamento** | Ocultar dados internos (`private`) e expor apenas métodos controlados (evitando *setters* perigosos como `setSaldo`). | Protege as regras de negócio (invariantes) e permite alterar a lógica interna sem quebrar outros módulos. |
| **Herança (`extends`)** | Uma subclasse herda atributos e métodos de uma superclasse (relação *"é um"*). | Reaproveita estrutura em hierarquias reais (`ContaCorrente` é uma `ContaBancaria`). |
| **Polimorfismo** | Tratar diferentes objetos sob um mesmo tipo (interface ou superclasse), executando o comportamento real de cada um em tempo de execução. | Permite estender sistemas (novos meios de pagamento, fretes ou descontos) sem alterar código existente. |

### Polimorfismo Estático vs. Dinâmico

* **Estático (Compilação):** *Sobrecarga (Overloading)* — vários métodos com o mesmo nome e assinaturas (parâmetros) diferentes na mesma classe.
* **Dinâmico (Execução):** *Sobrescrita (Overriding)* com `@Override` — a JVM decide qual método executar de acordo com a instância real no Heap.

---

## 3. Tipos de Classes e Estruturas em Java

| Tipo | Palavra-Chave | Quando usar? |
| :--- | :--- | :--- |
| **Classe Concreta** | `class` | Molde padrão que pode ser instanciado com `new`. |
| **Classe Abstrata** | `abstract class` | Base comum incompleta que compartilha atributos/métodos, mas não pode ser instanciada diretamente. |
| **Interface** | `interface` | Contrato de comportamentos que uma ou mais classes implementam (`implements`). |
| **Enumeração** | `enum` | Conjunto fixo de constantes que também pode possuir atributos e métodos (enum rico). |
| **Registro** | `record` *(Java 16+)* | Classe imutável concisa para transporte de dados (gera construtor, getters, `equals`, `hashCode` e `toString`). |
| **Classe/Interface Selada** | `sealed` *(Java 17+)* | Restringe exatamente quais subclasses têm permissão (`permits`) para herdar ou implementar o tipo. |

---

## 4. Guia Completo de Palavras Reservadas em POO

### A. Modificadores de Acesso (Encapsulamento)

| Modificador | Mesma Classe | Mesmo Pacote | Subclasse (Outro Pacote) | Qualquer Lugar |
| :--- | :---: | :---: | :---: | :---: |
| `private` | ✅ | ❌ | ❌ | ❌ |
| *(sem modificador / package-private)* | ✅ | ✅ | ❌ | ❌ |
| `protected` | ✅ | ✅ | ✅ | ❌ |
| `public` | ✅ | ✅ | ✅ | ✅ |

### B. Herança, Contratos e Controle de Hierarquia

* `extends`: Herança entre classes (Java permite apenas herança simples de classes) ou entre interfaces.
* `implements`: Indica que uma classe cumpre o contrato de uma ou mais interfaces.
* `abstract`: Impede a instanciação direta da classe ou declara um método sem corpo obrigatório para as subclasses.
* `final`: Em classe proíbe herança; em método proíbe sobrescrita; em variável torna constante (atribuição única).
* `sealed` / `permits` / `non-sealed`: Controle rigoroso de quais classes podem estender ou implementar um tipo.
* `default`: Permite definir um método com implementação padrão dentro de uma `interface`.

### C. Instanciação, Referências e Ciclo de Vida

* `new`: Aloca memória no Heap e chama o construtor para criar um objeto.
* `this`: Referência ao objeto atual (diferencia atributos de parâmetros ou chama outro construtor com `this(...)`).
* `super`: Referência à superclasse imediata (chama o construtor da classe mãe com `super(...)` ou um método sobrescrito).
* `static`: Associa um atributo ou método à **classe** em si (compartilhado por todas as instâncias).
* `instanceof`: Verifica o tipo real de um objeto em tempo de execução (suporta *Pattern Matching* a partir do Java 16).
* `void` / `return`: `void` indica que o método não retorna valor; `return` devolve o resultado.
* `package` / `import`: Organizam classes em pacotes e importam tipos externos.
* `synchronized` / `volatile` / `transient`: Controle de concorrência (*thread-safety*) e exclusão na serialização.
* `@Override` *(anotação)*: Valida em tempo de compilação que um método da superclasse ou interface está realmente sendo sobrescrito.

---

## 5. Boas Práticas Corporativas

1. **Prefira Composição à Herança:** Use *"tem um"* (atributos) em vez de *"é um"* sempre que não houver especialização real.
2. **Programe para Interfaces, não para Implementações:** Use `List<Item>` em vez de `ArrayList<Item>`, ou `MetodoPagamento` em vez de `PagamentoPix`.
3. **Respeite o contrato de `Object`:** Sobrescreva `equals()` e `hashCode()` juntos quando dois objetos representarem a mesma entidade de negócio.
4. **Tell, Don't Ask (Diga, não pergunte):** Delegue os cálculos ao objeto que possui os dados em vez de extraí-los com vários *getters*.
5. **Aplique SOLID desde o início:** Responsabilidade Única (SRP), Aberto/Fechado (OCP), Substituição de Liskov (LSP), Segregação de Interfaces (ISP) e Inversão de Dependência (DIP).

---

## 6. Exemplos Desenvolvidos nesta Pasta

1. **`exemplo-01-banco`:** Encapsulamento rigoroso, exceções personalizadas, `abstract`, `protected`, `final` e `super`.
2. **`exemplo-02-checkout`:** `interface`, `implements`, métodos `default` e polimorfismo desacoplado.
3. **`exemplo-03-folha`:** `enum` rico com lógica de cálculo e contadores compartilhados com `static`.
4. **`exemplo-04-carrinho`:** Composição, `record` com validação compacta, listas imutáveis e padrão *Strategy*.
5. **`exemplo-05-notificacoes`:** Hierarquia fechada com `sealed`, `permits`, `non-sealed` e `instanceof` com *Pattern Matching*.

---

## 7. Lista de Exercícios Práticos

* [ ] **Exercício 1:** `EstoqueProduto` com encapsulamento rigoroso e invariantes (sem `setQuantidade`).
* [ ] **Exercício 2:** Locadora de veículos combinando herança (`Veiculo` -> `Carro`, `Caminhao`) e composição (`Locacao`).
* [ ] **Exercício 3:** Simulador de fretes polimórfico com interface `CalculadoraFrete` (sem `if/else`).
* [ ] **Exercício 4:** `enum TipoImposto` rico + `record NotaFiscal`.
* [ ] **Exercício 5:** `sealed interface ResultadoOperacao` (`Sucesso` / `Erro`) processado com *Pattern Matching*.