# BrasileirãoIF: Tabela de Campeonato em Java

Sistema de terminal para registrar times e resultados de partidas de um campeonato no formato do Brasileirão. O programa calcula a classificação, o líder, as vagas para a Libertadores e a zona de rebaixamento.

## O que foi implementado

- Cadastro de até 20 equipes. Depois que a primeira partida é registrada, não é possível cadastrar novas equipes.
- Registro de partidas com placar, cartões amarelos e cartões vermelhos de cada time.
- Pontuação: 3 pontos por vitória e 1 ponto por empate. O programa também atualiza o saldo de gols, os gols pró e o total de cartões de cada time.
- Critérios de desempate, nesta ordem: pontos, saldo de gols, gols pró, menos cartões vermelhos e menos cartões amarelos.
- Classificação ordenada com Bubble Sort, usando esses critérios.
- Menu com as opções:
  1. Cadastrar resultado de partida
  2. Ver dados da equipe líder
  3. Listar as equipes classificadas para a Libertadores (6 primeiras)
  4. Ver as equipes na zona de rebaixamento (4 últimas)
  5. Cadastrar nova equipe
  6. Sair

## Tecnologias

- Java (o projeto do NetBeans está configurado para `javac.source=21`)
- NetBeans / Ant (`build.xml`, `nbproject/`)

## Estrutura

```
BrasileiraoIF/BrasileiraoIF/src/brasileiraoif/
├── BrasileiraoIF.java   # main, menu, cadastro, ordenação e consultas
├── Partida.java         # dados da partida e atualização dos times
└── Times.java           # estatísticas de cada equipe
```

## Como executar

Pelo NetBeans: abra `BrasileiraoIF/BrasileiraoIF` como projeto e execute (classe principal `brasileiraoif.BrasileiraoIF`).

Pelo terminal, dentro de `BrasileiraoIF/BrasileiraoIF/`:

```sh
javac -d out src/brasileiraoif/*.java
java -cp out brasileiraoif.BrasileiraoIF
```

Os nomes dos times são lidos com `Scanner.next()`, ou seja, uma palavra por time (por exemplo, `Cruzeiro`, `AtleticoMG`).

## Autor

Aquiles Ascar
