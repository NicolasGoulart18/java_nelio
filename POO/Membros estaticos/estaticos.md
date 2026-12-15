# Membros Estáticos

## 1. Conceito

Em Java, membros **estáticos** (ou membros de classe) pertencem à classe, e não a uma instância específica.

Eles podem ser utilizados sem criar um objeto. Já os membros de instância pertencem a cada objeto criado.

Podemos declarar como estáticos:

- Atributos.
- Métodos.
- Constantes, geralmente combinando `static` e `final`.

## 2. Como utilizar

A forma mais clara de acessar um membro estático é pelo nome da classe:

```java
double result = Math.sqrt(25.0);
```

Também podemos criar nossos próprios membros estáticos:

```java
public class Calculator {
    public static final double PI = 3.14159;

    public static double square(double value) {
        return value * value;
    }
}
```

Utilização:

```java
double area = Calculator.PI * Calculator.square(2.0);
```

Não precisamos instanciar `Calculator` para chamar `square()` ou acessar `PI`.

## 3. Quando utilizar?

Membros estáticos fazem sentido quando o comportamento ou valor:

- Não depende dos dados de um objeto específico.
- Deve ser compartilhado pela classe.
- Representa uma operação utilitária, como um cálculo matemático.
- Representa uma constante comum a todos os objetos.

Exemplos conhecidos são métodos da classe `Math` e o método `main`, utilizado como ponto de entrada de uma aplicação Java.

## 4. Diferença entre membro estático e membro de instância

```java
public class Product {
    public static int totalProducts = 0;

    private String name;

    public Product(String name) {
        this.name = name;
        totalProducts++;
    }

    public String getName() {
        return name;
    }
}
```

- `totalProducts` é compartilhado pela classe.
- `name` pertence a cada objeto.
- Cada nova instância incrementa o contador compartilhado.

Exemplo de uso:

```java
Product first = new Product("Notebook");
Product second = new Product("Mouse");

System.out.println(Product.totalProducts); // 2
System.out.println(first.getName());        // Notebook
```

## 5. Regras importantes

- Um método estático não possui uma referência implícita a um objeto.
- Por isso, um método estático não pode acessar diretamente atributos ou métodos de instância.
- Um método estático pode acessar diretamente outros membros estáticos da classe.
- Membros de instância podem acessar membros estáticos.
- Uma classe de nível superior não pode ser declarada como `static`; essa possibilidade existe para classes aninhadas.

## 6. Erros comuns e observações

- Tentar acessar diretamente um atributo de instância dentro de um método estático.
- Achar que todo método utilitário precisa obrigatoriamente ser estático: a decisão depende de ele precisar ou não do estado de um objeto.
- Declarar tudo como `static` sem necessidade, dificultando a organização e o isolamento dos objetos.
- Confundir um atributo estático compartilhado com um atributo de instância, que possui um valor para cada objeto.

## 7. Resumo para revisão

- `static` indica que o membro pertence à classe.
- Membros estáticos podem ser acessados sem instanciar objetos.
- Membros de instância dependem de um objeto.
- Métodos estáticos não acessam diretamente membros de instância.
- `static final` é uma combinação comum para declarar constantes.
