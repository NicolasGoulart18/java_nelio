# Construtor

## Definição
* É uma operação especial da classe que executa no momento da **instanciação do objeto**.

## Usos Comuns
* **Inicialização:** Iniciar os valores dos atributos do objeto.
* **Injeção de dependência:** Permitir ou obrigar que o objeto receba dados ou dependências no momento de sua instanciação.

## Construtor Padrão
* Se nenhum construtor customizado for especificado, a classe disponibiliza automaticamente o construtor padrão (sem parâmetros):
  ```java
  Product p = new Product();
  ```

## Sobrecarga
* É possível especificar **mais de um construtor** na mesma classe, variando a lista de parâmetros (conceito de **sobrecarga**).

    public Product(String name,double price,int quantity){
        this.name=name;
    }

    quando eu uso this.name, eu me referencio ao atributo do objeto, mas se eu faço this.name=name mas sem o this, ele referencia o parametro