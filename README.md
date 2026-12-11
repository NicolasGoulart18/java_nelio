# Java Nelio

Exercícios práticos de Java desenvolvidos durante o curso do Nelio Alves, com foco em lógica de programação, orientação a objetos e membros estáticos.

## Organização

Cada diretório representa um exercício independente:

- `Triangulo`: cálculo e comparação de áreas de triângulos.
- `Estoque`: operações de entrada, saída e valor total de produtos.
- `EX1Retangulo`: área, perímetro e diagonal de um retângulo.
- `EX2Employee`: cálculo de salário líquido e aumento salarial.
- `EX3Nota`: cálculo de nota final e situação do aluno.
- `EX4Static`: conversão de dólar para real com IOF.
- `CalculatorStatic`: circunferência e volume usando membros estáticos.
- `POO`: anotações de estudo.

## Requisitos

JDK instalado (Java 17 ou superior recomendado). Confira com `java -version` e `javac -version`.

## Compilar todos os exercícios

Na raiz do repositório:

```bash
mkdir -p out
javac -d out $(find . -name "*.java")
```

No Windows PowerShell:

```powershell
$files = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d out $files
```

## Executar um exercício

Execute a classe principal pelo nome completo do pacote:

```bash
java -cp out Triangulo.application.Program
java -cp out Estoque.application.Program
java -cp out EX1Retangulo.application.Program
java -cp out EX2Employee.application.Program
java -cp out EX3Nota.application.Program
java -cp out EX4Static.application.Program
java -cp out CalculatorStatic.application.Program
```

Cada programa solicita os dados necessários no terminal. Escolha apenas uma classe principal por execução.

## VS Code

Abra a raiz do repositório no VS Code e instale o Extension Pack for Java. Certifique-se de que o JDK está configurado. Compilar a partir da raiz ajuda a manter a resolução dos pacotes consistente.
