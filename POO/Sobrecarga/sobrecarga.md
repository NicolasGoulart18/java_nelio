# Sobrecarga (Overloading)

## Conceito
A **sobrecarga** é um recurso que uma classe possui de oferecer mais de uma operação (método ou construtor) com o **mesmo nome**, porém com **diferentes listas de parâmetros**.

## Proposta de Melhoria (Classe de Estoque)
Na classe `Produto` utilizada para gerenciar o estoque, podemos aplicar sobrecarga nos construtores para dar mais flexibilidade na instanciação de novos objetos:

* **Construtor opcional:** recebe apenas `nome` e `preco` do produto. A `quantidade` em estoque passa a ser iniciada com o valor `0` por padrão.
* **Construtor padrão:** também é possível incluir um construtor sem parâmetros para permitir a instanciação vazia, caso necessário.

## Exemplo em Java

```java
public class Produto {
    public String nome;
    public double preco;
    public int quantidade;

    // Construtor padrão
    public Produto() {
    }

    // Construtor completo
    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Construtor opcional (Sobrecarga)
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0; // Opcional em Java, pois tipos int já iniciam com 0
    }
}