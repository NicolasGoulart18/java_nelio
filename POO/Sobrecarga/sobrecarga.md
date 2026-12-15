# Sobrecarga (Overloading)

## 1. Conceito

A **sobrecarga** é um recurso que permite declarar mais de um método ou construtor com o mesmo nome, desde que possuam **listas de parâmetros diferentes**.

As diferenças podem estar na quantidade, nos tipos ou na ordem dos parâmetros.

A sobrecarga permite oferecer diferentes formas de executar uma operação ou criar um objeto.

## 2. Como utilizar em Java

Podemos sobrecarregar métodos:

```java
public class Calculator {
    public int sum(int a, int b) {
        return a + b;
    }

    public double sum(double a, double b) {
        return a + b;
    }

    public int sum(int a, int b, int c) {
        return a + b + c;
    }
}
```

O Java identifica qual versão chamar com base nos argumentos informados:

```java
Calculator calculator = new Calculator();

System.out.println(calculator.sum(2, 3));       // 5
System.out.println(calculator.sum(2.5, 3.5));   // 6.0
System.out.println(calculator.sum(1, 2, 3));    // 6
```

Também podemos sobrecarregar construtores:

```java
public class Product {
    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price) {
        this(name, price, 0);
    }

    public Product(String name, double price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}
```

O primeiro construtor permite criar um produto sem informar a quantidade inicial. O segundo recebe todos os dados.

## 3. Quando utilizar?

Utilize sobrecarga quando uma mesma operação precisar aceitar diferentes conjuntos de informações, mas continuar representando a mesma intenção.

Exemplos:

- Criar um produto informando nome e preço ou todos os dados.
- Calcular uma soma com dois ou três valores.
- Oferecer diferentes formas de inicializar um objeto.
- Facilitar a utilização de uma classe sem criar nomes diferentes para operações essencialmente iguais.

Evite criar sobrecargas que tenham comportamentos muito diferentes ou que tornem a chamada confusa.

## 4. Regras importantes

- O nome do método ou construtor deve ser o mesmo.
- A lista de parâmetros precisa ser diferente.
- Alterar somente o tipo de retorno **não** caracteriza sobrecarga.
- Os modificadores de acesso e o tipo de retorno podem variar, mas isso não substitui a necessidade de parâmetros diferentes.
- A sobrecarga também pode ocorrer entre métodos estáticos, desde que as listas de parâmetros sejam diferentes.

## 5. Mini exemplo prático: produto em estoque

Imagine que um produto possa ser cadastrado com quantidade inicial ou sem ela:

```java
Product productA = new Product("Keyboard", 150.00);
Product productB = new Product("Monitor", 900.00, 5);
```

No primeiro caso, o construtor inicia a quantidade com zero. No segundo, utiliza a quantidade informada.

Isso oferece flexibilidade sem precisar criar nomes como `createProductWithoutQuantity()` e `createProductWithQuantity()`.

## 6. Erros comuns e observações

- Tentar sobrecarregar métodos alterando apenas o tipo de retorno.
- Confundir sobrecarga (`overloading`) com sobrescrita (`overriding`): são conceitos diferentes.
- Criar muitas versões sem necessidade, tornando a API difícil de entender.
- Não observar que a ordem dos tipos dos parâmetros também pode diferenciar assinaturas.

## 7. Resumo para revisão

- Sobrecarga permite usar o mesmo nome com listas de parâmetros diferentes.
- Pode ser aplicada a métodos e construtores.
- A diferença pode estar na quantidade, nos tipos ou na ordem dos parâmetros.
- Mudar apenas o retorno não é suficiente.
- O objetivo é oferecer diferentes formas de realizar uma operação relacionada.
