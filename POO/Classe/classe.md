# Classe

## 1. Conceito

Uma **classe** é um tipo estruturado que define os dados e os comportamentos que os objetos daquele tipo podem possuir. Ela funciona como um modelo a partir do qual criamos objetos.

Uma classe pode conter:

- **Atributos (campos):** representam os dados ou o estado do objeto.
- **Métodos:** representam as operações ou comportamentos do objeto.
- **Construtores:** definem como um objeto pode ser inicializado.

Outros recursos da orientação a objetos, como encapsulamento, herança e polimorfismo, também são aplicados às classes.

> **Classe não é objeto:** a classe descreve a estrutura; o objeto é uma instância concreta criada a partir dela.

## 2. Como funciona em Java

Declaramos uma classe com a palavra-chave `class`. Dentro dela, definimos seus atributos e métodos.

```java
public class Product {
    String name;
    double price;
        
    double totalValueInStock(int quantity) {
        return price * quantity;
    }
}
```

Para criar um objeto, utilizamos o operador `new`:

```java
Product product = new Product();
product.name = "Notebook";
product.price = 3500.00;

double total = product.totalValueInStock(2);
```

Nesse exemplo:

- `Product` é a classe.
- `product` é uma variável que referencia o objeto.
- `name` e `price` são atributos.
- `totalValueInStock()` é um método.

## 3. Quando utilizar?

Utilize classes quando precisar representar um conceito do domínio do programa que reúna **dados e operações relacionadas**.

Exemplos:

- `Product`: nome, preço e operações de estoque.
- `Customer`: dados e operações relacionadas a um cliente.
- `BankAccount`: titular, saldo, depósito e saque.
- `EmailService`: operações relacionadas ao envio de e-mails.

Nem toda classe precisa representar uma entidade física. Classes também podem organizar serviços, controladores, utilitários, repositórios e outras responsabilidades.

## 4. Mini exemplo prático

Uma classe simples para representar um retângulo:

```java
public class Rectangle {
    double width;
    double height;

    double area() {
        return width * height;
    }
}
```

Utilização:

```java
Rectangle rectangle = new Rectangle();
rectangle.width = 5.0;
rectangle.height = 3.0;

System.out.println(rectangle.area()); // 15.0
```

O objeto guarda suas próprias medidas e oferece um método para calcular a área.

## 5. Erros comuns e observações

- Confundir a classe com o objeto criado a partir dela.
- Pensar que atributos e métodos são a mesma coisa: atributos guardam dados; métodos executam operações.
- Criar uma classe sem uma responsabilidade clara.
- Acessar atributos diretamente em exemplos simples é útil para entender o conceito, mas em classes de domínio normalmente aplicamos encapsulamento.

## 6. Resumo para revisão

- Classe é um modelo que define atributos e comportamentos.
- Objeto é uma instância de uma classe.
- Atributos representam estado; métodos representam comportamento.
- O operador `new` cria uma instância.
- Classes podem representar entidades, serviços, controladores e utilitários.
