package br.edu.ifpi;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ResultadoAlunoTest {

  // ---------- classificar() ----------

  @Test
  void deveAprovarNotaOito() {
    // Arrange: preparar o objeto e a entrada.
    ResultadoAluno aluno = new ResultadoAluno();
    double nota = 8.0;

    // Act: executar o comportamento que queremos verificar.
    String resultado = aluno.classificar(nota);

    // Assert: comparar o resultado esperado com o obtido.
    assertEquals("Aprovado", resultado);
  }

  @Test
  void deveReprovarNotaSeis() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Reprovado", aluno.classificar(6.0));
  }

  @Test
  void deveAprovarNotaSete() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Aprovado", aluno.classificar(7.0));
  }

  // Valores limite: 6.9 e 7.1
  @Test
  void deveReprovarMaiorNotaReprovada() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Reprovado", aluno.classificar(6.9));
  }

  @Test
  void deveAprovarAcimaDoLimite() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Aprovado", aluno.classificar(7.1));
  }

  // ---------- calcularMedia() ----------

  @Test
  void deveCalcularMediaDuasNotasDiferentes() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(7.0, aluno.calcularMedia(6.0, 8.0));
  }

  @Test
  void deveCalcularMediaDuasNotasIguais() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(6.0, aluno.calcularMedia(6.0, 6.0));
  }

  @Test
  void deveCalcularMediaNotasDecimais() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(8.35, aluno.calcularMedia(8.4, 8.3), 0.001);
  }

  @Test
  void deveCalcularMediaNosExtremosDoDominio() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(0.0, aluno.calcularMedia(0.0, 0.0));
    assertEquals(10.0, aluno.calcularMedia(10.0, 10.0));
  }

  // ---------- classificarDesempenho() ----------
  // Rodada 1: representantes de cada classe de equivalência
  // Rodada 2: valores limite com uma casa decimal

  @Test
  void desempenhoInsuficiente() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Insuficiente", aluno.classificarDesempenho(3.0));
  }

  @Test
  void desempenhoRegular() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Regular", aluno.classificarDesempenho(6.0));
  }

  @Test
  void desempenhoBom() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(8.0));
  }

  @Test
  void desempenhoExcelente() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(9.5));
  }

  @Test
  void desempenhoLimiteInferior() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Insuficiente", aluno.classificarDesempenho(0.0));
  }

  @Test
  void desempenhoAbaixoDeCinco() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Insuficiente", aluno.classificarDesempenho(4.9));
  }

  @Test
  void desempenhoFronteiraCinco() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Regular", aluno.classificarDesempenho(5.0));
  }

  @Test
  void desempenhoAbaixoDeSete() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Regular", aluno.classificarDesempenho(6.9));
  }

  @Test
  void desempenhoFronteiraSete() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(7.0));
  }

  @Test
  void desempenhoAbaixoDeNove() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(8.9));
  }

  @Test
  void desempenhoFronteiraNove() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(9.0));
  }

  @Test
  void desempenhoLimiteSuperior() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(10.0));
  }

  // ---------- verificarAprovacao(): tabela de decisão R1..R8 ----------

  @Test
  void aprovacaoR1_todasAtendidas() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(true, aluno.verificarAprovacao(8.0, 90.0, true));
  }

  @Test
  void aprovacaoR2_faltaAtividades() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(8.0, 90.0, false));
  }

  @Test
  void aprovacaoR3_faltaFrequencia() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(8.0, 60.0, true));
  }

  @Test
  void aprovacaoR4_faltaFrequenciaEAtividades() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(8.0, 60.0, false));
  }

  @Test
  void aprovacaoR5_faltaMedia() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(5.0, 90.0, true));
  }

  @Test
  void aprovacaoR6_faltaMediaEAtividades() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(5.0, 90.0, false));
  }

  @Test
  void aprovacaoR7_faltaMediaEFrequencia() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(5.0, 60.0, true));
  }

  @Test
  void aprovacaoR8_nenhumaCondicao() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(5.0, 60.0, false));
  }

  @Test
  void aprovacaoLimitesMinimos() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(true, aluno.verificarAprovacao(7.0, 75.0, true));
  }

  @Test
  void aprovacaoMediaAbaixoDoLimite() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(6.9, 75.0, true));
  }

  @Test
  void aprovacaoFrequenciaAbaixoDoLimite() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals(false, aluno.verificarAprovacao(7.0, 74.9, true));
  }
}
