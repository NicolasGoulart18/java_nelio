# Classes são tipos referência

Variáveis cujo tipo são classes não devem ser enxergadas como **caixas**, mas sim como **tentáculos (ponteiros)** para caixas.

![Diagrama de variáveis como ponteiros para caixas](image.png)

Quando você cria uma variável, ela vai para a **stack**. Quando você instancia o objeto, ele é guardado no **heap** em um endereço de memória. Logo em seguida, na **stack**, em vez de ficar vazia, a variável armazena esse endereço de memória.



## Valor `null`

Tipos referência aceitam o valor `null`, que indica que a variável não aponta para ninguém.

![Variável apontando para null](image-2.png)

## Tipos primitivos são tipos valor

Em Java, tipos primitivos são **tipos valor**. Eles são **caixas**, e não ponteiros.

![Tipos primitivos como caixas na memória](image-3.png)

## Valores padrão

Quando alocamos (`new`) qualquer tipo estruturado (classe ou array), são atribuídos valores padrão aos seus elementos:

* **números:** `0`
* **boolean:** `false`
* **char:** caractere código `0`
* **objeto:** `null`

Exemplo:

```java
Product p = new Product();
```

Na memória, o objeto é inicializado com:

* `name`: `null`
* `price`: `0.0`
* `quantity`: `0`