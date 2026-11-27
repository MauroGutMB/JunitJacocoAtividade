# Projeto Notas — Aula 14: Testes Automatizados de Unidade

- **Instituição:** Instituto Federal do Piauí (IFPI) — Campus Corrente
- **Curso:** Tecnólogo em Análise e Desenvolvimento de Sistemas
- **Disciplina:** Engenharia de Software III)
- **Professor:** Misael Costa
- **Alunos:** Mauro Gutemberg & Ray Dias

Projeto Java 21 com JUnit Jupiter 5.13.4 e JaCoCo 0.8.14. A classe de negócio é
`src/main/java/br/edu/ifpi/ResultadoAluno.java` e os testes ficam em
`src/test/java/br/edu/ifpi/ResultadoAlunoTest.java`.

## Como executar

```bash
mvn clean verify
```

O relatório de cobertura é gerado em `target/site/jacoco/index.html`.

**Resultado atual:** 32 testes, 0 falhas.
Cobertura JaCoCo: **100% das instruções (57/57), 100% dos ramos (14/14) e 100% das linhas (13/13)**.

---

## Desafio 01 — Cálculo da média

**Especificação:** `double calcularMedia(double nota1, double nota2)` retorna a média aritmética
(soma ÷ 2) de duas notas válidas (0 a 10), arredondada para duas casas. Não há validação de entradas.

### Casos de teste (definidos antes do código)

| Caso | Nota 1 | Nota 2 | Esperado | Motivo |
|------|--------|--------|----------|--------|
| CT01 | 6,0 | 6,0 | 6,0 | duas notas iguais |
| CT02 | 6,0 | 8,0 | 7,0 | duas notas diferentes |
| CT03 | 8,4 | 8,3 | 8,35 | notas decimais (comparadas com tolerância) |
| CT04 | 0,0 / 10,0 | 0,0 / 10,0 | 0,0 / 10,0 | extremos válidos do domínio |

### Respostas

- **Um teste pode cobrir tudo?** Um único cálculo já executa 100% das instruções do método e os
  ramos não se aplicam (não há decisões). Mesmo assim, entradas diferentes são necessárias: a
  cobertura mede *o que foi executado*, não *se o resultado está correto*. Um código que devolvesse só `nota1` passaria em CT01 (notas iguais), mas falharia em CT02.
- **Duas notas iguais / diferentes / decimais / extremos:** cobertos por CT01–CT04, respectivamente.

---

## Desafio 02 — Classificação de desempenho

| Faixa da média | Resultado |
|----------------|-----------|
| 0 ≤ média < 5 | Insuficiente |
| 5 ≤ média < 7 | Regular |
| 7 ≤ média < 9 | Bom |
| 9 ≤ média ≤ 10 | Excelente |

### Rodada 1 — Equivalência (um representante por classe)

| Caso | Média | Esperado | Técnica |
|------|-------|----------|---------|
| CT01 | 3,0 | Insuficiente | Equivalência |
| CT02 | 6,0 | Regular | Equivalência |
| CT03 | 8,0 | Bom | Equivalência |
| CT04 | 9,5 | Excelente | Equivalência |

Esses quatro casos cobrem 100% das instruções e dos ramos, mas **não** verificam as fronteiras.

### Rodada 2 — Valor limite (uma casa decimal)

| Caso | Média | Esperado | O que verifica |
|------|-------|----------|--------------------------|
| CT05 | 0,0 | Insuficiente | Extremo inferior do domínio |
| CT06 | 4,9 | Insuficiente | Imediatamente abaixo da fronteira 5 |
| CT07 | 5,0 | Regular | Fronteira: 5 já pertence a Regular |
| CT08 | 6,9 | Regular | Imediatamente abaixo da fronteira 7 |
| CT09 | 7,0 | Bom | Fronteira |
| CT10 | 8,9 | Bom | Imediatamente abaixo da fronteira 9 |
| CT11 | 9,0 | Excelente | Fronteira |
| CT12 | 10,0 | Excelente | Extremo superior do domínio |

### Respostas

- **O que os novos casos verificam?** A rodada 1 confirma que cada faixa devolve o rótulo certo;
  a rodada 2 confirma onde uma faixa termina e a outra começa, isto é, se os operadores `<` e
  `<=` estão corretos. É o tipo de erro (off-by-one) que equivalência sozinha não encontra.
- **Defeito proposital (`<` trocado por `<=`):** com `if (media <= 5)` a média 5,0 passa a ser
  *Insuficiente* em vez de *Regular*.

  | Entrada | Esperado | Com `<= 5` | Teste |
  |---------|----------|------------|-------|
  | 3,0 | Insuficiente | Insuficiente | passa |
  | 6,0 | Regular | Regular | passa |
  | 8,0 | Bom | Bom | passa |
  | 9,5 | Excelente | Excelente | passa |
  | **5,0** | **Regular** | **Insuficiente** | **falha** |

  Os quatro representantes mantêm 100% de cobertura de ramos e não detectam o defeito; só o caso
  5,0 o revela. Cobertura alta não significa ausência de defeitos.
- **Defeito real encontrado neste projeto:** a versão anterior de `classificarDesempenho` usava
  `media <= 5` e `media <= 6.99`/`8.99`, e o teste `testarDesempenhoRegular1` *esperava*
  "Insuficiente" para 5,0 — ou seja, o teste reproduzia o defeito em vez de verificar a regra.
  Corrigi o código (`< 5`, `< 7`, `< 9`, sem depender de 6.99/8.99, que falhariam para 6.995) e o
  teste (5,0 → Regular).
- **Qual entrada exercita um retorno ainda não coberto?** No exemplo do relatório (testes com 6,0,
  8,0 e 9,5), o `return "Insuficiente"` fica vermelho; qualquer média abaixo de 5 (ex.: 3,0) o cobre.

---

## Desafio 03 — Aprovação acadêmica

`boolean verificarAprovacao(double media, double frequencia, boolean atividadesEntregues)` retorna
`true` somente se **média ≥ 7,0**, **frequência ≥ 75%** e **todas as atividades entregues**.

### Tabela de decisão (3 condições → 2³ = 8 regras)

| Condição / ação | R1 | R2 | R3 | R4 | R5 | R6 | R7 | R8 |
|-----------------|----|----|----|----|----|----|----|----|
| Média ≥ 7? | V | V | V | V | F | F | F | F |
| Frequência ≥ 75? | V | V | F | F | V | V | F | F |
| Atividades entregues? | V | F | V | F | V | F | V | F |
| **Aprovado?** | **V** | F | F | F | F | F | F | F |

### Casos de teste (um por regra + limites)

| Caso | Média | Freq. | Atividades | Esperado |
|------|-------|-------|------------|----------|
| R1 | 8,0 | 90 | sim | true |
| R2 | 8,0 | 90 | não | false |
| R3 | 8,0 | 60 | sim | false |
| R4 | 8,0 | 60 | não | false |
| R5 | 5,0 | 90 | sim | false |
| R6 | 5,0 | 90 | não | false |
| R7 | 5,0 | 60 | sim | false |
| R8 | 5,0 | 60 | não | false |
| Limite | 7,0 | 75 | sim | true |
| Limite | 6,9 | 75 | sim | false |
| Limite | 7,0 | 74,9 | sim | false |

### Respostas

- **O que a tabela de decisão acrescentou?** Ela força a enumeração *sistemática* de todas as
  combinações das condições, evitando esquecer casos. Mostra que apenas R1 aprova e que as outras
  sete regras são de reprovação por motivos distintos. Os testes de limite (7,0 e 75) completam
  a técnica, pois a tabela trata cada condição como V/F e não verifica os operadores `>=`.
