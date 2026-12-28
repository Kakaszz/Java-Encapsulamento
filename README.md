# Java-Encapsulamento

Projeto acadêmico em Java que demonstra conceitos de **encapsulamento** e **orientação a objetos** por meio de um cadastro simples de alunos.

## Funcionalidades

- Guarda nome, idade, matrícula e duas notas de cada aluno
- Calcula a média das notas
- Informa se o aluno foi aprovado (média maior ou igual a 6,0)
- Imprime os dados de cada aluno no console

## Conceitos aplicados

- **Encapsulamento:** atributos `private`, acessados por métodos *getters* e *setters*
- **Construtores:** um padrão (sem parâmetros) e um completo
- **Classes e objetos:** a classe `Aluno` é usada para criar três alunos

## Estrutura

```
src/uscs/
├── Aluno.java        # Classe com os dados e as regras do aluno
└── TestaAluno.java   # Classe principal (main)
```

## Como executar

**Pelo NetBeans:** abra a pasta do projeto em *File > Open Project*, clique com o botão direito em `TestaAluno.java` e escolha *Run File*.

**Pelo terminal** (com o JDK instalado), na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/uscs/*.java
java -cp out uscs.TestaAluno
```

## Resultado esperado

| Aluno        | Nota 1 | Nota 2 | Média | Situação  |
|--------------|--------|--------|-------|-----------|
| Ana Souza    | 7,0    | 3,0    | 5,0   | Reprovado |
| Bia Nunes    | 3,0    | 9,0    | 6,0   | Aprovado  |
| Paulo Santos | 6,0    | 8,0    | 7,0   | Aprovado  |

## Autor

[Kakaszz](https://github.com/Kakaszz)