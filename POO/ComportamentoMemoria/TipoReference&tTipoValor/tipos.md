# Classes são tipos referência

Variáveis cujo tipo são classes não devem ser enxergadas como **caixas**, mas sim como **tentáculos (ponteiros)** para caixas.

![Diagrama de variáveis como ponteiros para caixas](image.png)

Quando você cria uma variável, ela vai para a **stack**. Quando você instancia o objeto, ele é guardado no **heap** em um endereço de memória. Logo em seguida, na **stack**, em vez de ficar vazia, a variável armazena esse endereço de memória.

![Alocação na stack e no heap](image-1.png)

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

## Tipos referência vs. tipos valor

| CLASSE | TIPO PRIMITIVO |
| :--- | :--- |
| Vantagem: usufrui de todos os recursos OO | Vantagem: é mais simples e mais performático |
| Variáveis são ponteiros | Variáveis são caixas |
| Objetos precisam ser instanciados usando `new`, ou apontar para um objeto já existente | Não instancia. Uma vez declarados, estão prontos para uso |
| Aceita valor `null` | Não aceita valor `null` |
| `Y = X;` ("Y passa a apontar para onde X aponta") | `Y = X;` ("Y recebe uma cópia de X") |
| Objetos instanciados no heap | "Objetos" instanciados no stack |
| Objetos não utilizados são desalocados em um momento próximo pelo *garbage collector* | "Objetos" são desalocados imediatamente quando seu escopo de execução é finalizado |