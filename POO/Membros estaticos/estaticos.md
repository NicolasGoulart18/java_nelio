# Membros Estáticos

## Definição

- **Membros de classe:** também chamados de membros estáticos, em oposição aos membros de instância.
- **Independência de objetos:** fazem sentido independentemente de objetos e não precisam de uma instância para serem chamados.
- **Forma de acesso:** são chamados diretamente pelo nome da classe (ex.: `NomeDaClasse.membro`).

## Aplicações comuns

- **Classes utilitárias:** agrupam operações auxiliares que não dependem do estado de um objeto.
  - Exemplo: `Math.sqrt(double)`.
- **Constantes:** valores fixos compartilhados pela aplicação, normalmente declarados com `static final`.

## Regras de acesso

- Um método estático não pode acessar diretamente membros de instância, pois não possui uma referência implícita a um objeto.
- Membros de instância dependem de um objeto criado para existir e ser acessados.
- Uma classe de nível superior em Java não pode ser declarada como `static`; essa palavra pode ser usada em classes aninhadas.

## Comparação

No exemplo de triângulos, `x.area()` e `y.area()` são chamadas de instância: o cálculo depende dos dados de cada objeto. Já uma constante como `Calculator.PI` pode ser acessada diretamente pela classe.
