# Encapsulamento

## 1. Conceito

O **encapsulamento** é um princípio da orientação a objetos que consiste em esconder detalhes internos de implementação e expor apenas operações que permitam utilizar o objeto de maneira controlada.

A própria classe deve proteger suas regras e manter o objeto em um **estado consistente**.

Uma analogia é um aparelho de som: não precisamos acessar seus circuitos internos para aumentar o volume ou trocar de música. Utilizamos os controles que o aparelho disponibiliza.

## 2. Como funciona em Java

Um dos recursos utilizados para implementar encapsulamento são os modificadores de acesso. O modificador `private` restringe o acesso direto ao membro à própria classe.

```java
public class Product {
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
}
```

- `private`: impede o acesso direto ao atributo fora da classe.
- `public`: permite que outras partes do programa chamem o método.
- Getter: disponibiliza a leitura de um valor.
- Setter: permite alterar um valor de maneira controlada.

**Importante:** encapsulamento não significa criar obrigatoriamente um getter e um setter para cada atributo. A classe deve expor somente as operações que fazem sentido.

## 3. Quando utilizar?

Utilize encapsulamento quando precisar:

- Proteger os dados internos de uma classe.
- Validar alterações antes de modificar um atributo.
- Impedir mudanças que violem regras de negócio.
- Esconder detalhes que não precisam ser conhecidos por quem utiliza a classe.
- Permitir que a implementação interna mude sem obrigar todo o restante do programa a mudar.

Por exemplo, em uma conta bancária, não é adequado permitir que qualquer classe altere diretamente o saldo. É melhor disponibilizar operações como depósito e saque.

## 4. Mini exemplo prático: conta bancária

```java
public class Account {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            throw new IllegalArgumentException("Invalid withdrawal");
        }

        balance -= amount;
    }
}
```

Nesse exemplo:

- O saldo é privado e não pode ser alterado diretamente por outras classes.
- O getter permite consultar o saldo.
- O depósito e o saque são operações controladas pela própria classe.
- As validações protegem o objeto contra valores inválidos e saques acima do saldo.

## 5. Quando não criar um setter?

Nem todo atributo precisa permitir alteração livre.

No exemplo de uma conta, podemos consultar o saldo com `getBalance()`, mas não oferecer `setBalance()`. O saldo deve mudar por meio de operações como depósito e saque, que representam as regras do domínio.

A mesma ideia aparece no exercício de estoque: em vez de alterar a quantidade diretamente, podemos utilizar métodos como `addProducts()` e `removeProducts()`.

## 6. Erros comuns e observações

- Criar getters e setters automaticamente para todos os atributos sem avaliar se são necessários.
- Achar que tornar um atributo `private` sozinho garante todas as regras de negócio: os métodos públicos também precisam validar as operações.
- Permitir alterações diretas em dados que deveriam ser modificados por operações específicas.
- Confundir encapsulamento com esconder absolutamente tudo: a classe deve expor uma interface pública útil e clara.

## 7. Resumo para revisão

- Encapsulamento protege os detalhes internos da classe.
- `private` restringe o acesso direto aos atributos.
- Getters permitem consultar valores; setters podem permitir alterações controladas.
- Nem todo atributo precisa de setter ou getter.
- Métodos de negócio podem proteger regras e manter o estado do objeto consistente.
