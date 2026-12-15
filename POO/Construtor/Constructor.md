# Construtores e palavra-chave `this`

## 1. Conceito de construtor

O **construtor** é uma estrutura especial da classe executada durante a criação de um objeto. Seu principal objetivo é inicializar o estado do objeto, deixando-o pronto para ser utilizado.

Características:

- Possui o mesmo nome da classe.
- Não declara tipo de retorno, nem mesmo `void`.
- Pode receber parâmetros.
- Pode existir em mais de uma versão na mesma classe, por meio de sobrecarga.

## 2. Como utilizar

Declaramos um construtor dentro da classe:

```java
public class Product {
    String name;
    double price;
    int quantity;

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
```

Criamos o objeto passando os argumentos exigidos:

```java
Product product = new Product("Notebook", 3500.00, 10);
```

Assim, os atributos já recebem seus valores no momento da instanciação.

## 3. Construtor padrão e construtor sem parâmetros

Se nenhum construtor for declarado na classe, o compilador disponibiliza um **construtor padrão**, sem parâmetros.

```java
Product product = new Product();
```

Atenção: quando declaramos qualquer construtor, o compilador deixa de fornecer automaticamente esse construtor padrão. Se ainda precisarmos criar objetos sem argumentos, devemos declarar um construtor sem parâmetros explicitamente:

```java
public Product() {
}
```

Um construtor sem parâmetros escrito pelo programador não é o construtor padrão fornecido automaticamente pelo compilador.

## 4. Quando utilizar?

Use construtores para:

- Inicializar os atributos obrigatórios de um objeto.
- Evitar que o objeto comece em um estado incompleto ou inválido.
- Receber dependências necessárias para o funcionamento da classe.
- Oferecer diferentes formas válidas de criação, usando sobrecarga quando fizer sentido.

## 5. Palavra-chave `this`

`this` é uma referência ao **próprio objeto**, disponível em métodos e construtores de instância.

### Diferenciar atributo de parâmetro

Quando o parâmetro possui o mesmo nome do atributo, usamos `this` para indicar que estamos acessando o atributo do objeto:

```java
public Product(String name, double price) {
    this.name = name;
    this.price = price;
}
```

- `this.name`: atributo pertencente ao objeto atual.
- `name`: parâmetro recebido pelo construtor.

### Encadear construtores

Também podemos usar `this(...)` para chamar outro construtor da mesma classe. Essa chamada deve ser a primeira instrução do construtor:

```java
public Product(String name, double price) {
    this(name, price, 0);
}

public Product(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
}
```

Dessa forma, evitamos repetir a inicialização dos atributos.

## 6. Mini exemplo prático

Uma conta bancária pode ser criada com ou sem depósito inicial:

```java
public class Account {
    private String holder;
    private double balance;

    public Account(String holder) {
        this.holder = holder;
    }

    public Account(String holder, double initialDeposit) {
        this(holder);
        deposit(initialDeposit);
    }

    public void deposit(double amount) {
        balance += amount;
    }
}
```

O segundo construtor reutiliza o primeiro e inicializa o saldo por meio de uma operação da própria classe.

## 7. Erros comuns e observações

- Declarar um tipo de retorno no construtor: isso o transforma em um método comum.
- Esquecer que o construtor padrão automático deixa de existir quando declaramos outro construtor.
- Confundir `this` com a classe: `this` referencia o objeto atual.
- Colocar `this(...)` depois de outra instrução: a chamada a outro construtor precisa ser a primeira.
- Repetir código de inicialização em vários construtores quando o encadeamento poderia ser utilizado.

## 8. Resumo para revisão

- Construtores inicializam objetos e têm o mesmo nome da classe.
- Não possuem tipo de retorno.
- O compilador só fornece o construtor padrão quando nenhum construtor foi declarado.
- `this` referencia o objeto atual.
- `this(...)` chama outro construtor da mesma classe e deve ser a primeira instrução.
