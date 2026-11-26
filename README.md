# Projeto Notas — IFPI

Exemplo mínimo de testes de unidade com Java 21, JUnit Jupiter 5.13.4 e JaCoCo 0.8.14.

Abra o pom.xml no IntelliJ ou importe como Existing Maven Projects no Eclipse.
O tutorial completo está um nível acima: Tutorial.html (abrir no navegador) e LEIA_PRIMEIRO.md.

Com Maven instalado, execute nesta pasta:

```bash
mvn clean verify
```

São três testes. O relatório de cobertura será gerado em target/site/jacoco/index.html.

Para executar apenas um caso e observar cobertura parcial:

```bash
mvn clean verify "-Dtest=ResultadoAlunoTest#deveAprovarNotaOito"
```

A classe recebe notas finitas entre 0 e 10, como pré-condição didática. A validação de entradas será uma evolução futura.
