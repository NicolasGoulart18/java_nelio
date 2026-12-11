# Membros Estáticos

## Definição
* **Membros de classe:** Também chamados de membros estáticos, em oposição aos membros de instância.
* **Independência de objetos:** Fazem sentido independentemente de objetos e não precisam de uma instância para serem chamados.
* **Forma de acesso:** São chamados diretamente a partir do próprio nome da classe (ex: `NomeDaClasse.Membro`).

## Aplicações Comuns
* **Classes utilitárias:** Agrupamento de métodos auxiliares que não dependem do estado de um objeto.
  * **Exemplo:** `Math.sqrt(double)` — aqui `Math` é o nome da classe, e não de um objeto instanciado.
* **Declaração de constantes:** Valores fixos compartilhados por toda a aplicação.

## Classes Estáticas e Regras de Acesso
* **Classe estática:** Uma classe que possui **somente membros estáticos** pode ser definida como uma classe estática, e **não poderá ser instanciada**.
* **Chamada dentro de métodos estáticos:** Não é possível chamar diretamente um método que **não** é estático (membro de instância) dentro de um método `static`.

## Comparação: Membros Estáticos vs. Membros de Instância
* **Membros de instância:** Dependem de um objeto criado para existir e ser acessado.
  * **Exemplo (Triângulo):** Quando chamamos `x.area()` e `y.area()`, estamos acessando membros de instância, pois o cálculo depende dos dados específicos de cada objeto (`x` e `y`), diferentemente de uma classe estática.