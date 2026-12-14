# Encapsulamento

## Conceito
* É um princípio que consiste em **esconder detalhes de implementação** de uma classe, expondo apenas operações seguras que mantenham os objetos em um estado consistente.
* **Regra de ouro:** o objeto deve sempre estar em um estado consistente, e a própria classe deve garantir isso.

## Analogia
* **Aparelho de som:** internamente, o aparelho possui vários circuitos e operações acontecendo, mas o usuário não tem acesso direto a eles para evitar danos ao equipamento. Por isso, o aparelho expõe apenas controles seguros (compartimento de CD, trocar música, aumentar e diminuir o volume).

## Regra Geral Básica
* Um objeto **não** deve expor nenhum atributo diretamente (utilizar o modificador de acesso `private`).
* Os atributos devem ser acessados e modificados por meio de métodos `get` e `set`.

## Padrão para Implementação de Getters e Setters

```java
private String name;
private double price;

public String getName() {
    return name;
}

public void setName(String name) {
    this.name = name;
}

public double getPrice() {
    return price;
}

public void setPrice(double price) {
    this.price = price;
}
    