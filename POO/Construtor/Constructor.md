# Construtor

## Definição
- É uma operação especial da classe que executa no momento da **instanciação do objeto**.

## Usos Comuns
- **Inicialização:** Iniciar os valores dos atributos do objeto.
- **Injeção de dependência:** Permitir ou obrigar que o objeto receba dados ou dependências no momento de sua instanciação.

## Construtor Padrão
- Se nenhum construtor customizado for especificado, a classe disponibiliza automaticamente o construtor padrão (sem parâmetros):

```java
Product p = new Product();
```

## Sobrecarga
- É possível especificar **mais de um construtor** na mesma classe, variando a lista de parâmetros (conceito de **sobrecarga**).

## Palavra `this`
- É uma referência para o **próprio objeto**.

### Usos Comuns
- Diferenciar **atributos** de **variáveis locais** (parâmetros) quando possuem o mesmo nome.
- Passar o próprio objeto como argumento na chamada de um método ou construtor.

### Exemplo: Diferenciar atributos de variáveis locais

```java
public Product(String name, double price, int quantity) {
    this.name = name;
    this.price = price;
    this.quantity = quantity;
}
```

- `this.name`: referencia o **atributo do objeto**.
- `name` (sem o `this`): referencia a **variável local / parâmetro** recebido pelo construtor.

![Diferenciar atributos de variáveis locais](image-1.png)