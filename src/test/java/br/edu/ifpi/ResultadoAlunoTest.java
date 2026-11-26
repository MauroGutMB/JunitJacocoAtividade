package br.edu.ifpi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultadoAlunoTest {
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
    String resultado = aluno.classificar(6.0);
    assertEquals("Reprovado", resultado);
  }

  @Test
  void deveAprovarNotaSete() {
    ResultadoAluno aluno = new ResultadoAluno();
    String resultado = aluno.classificar(7.0);
    assertEquals("Aprovado", resultado);
  }

  // Calcular média entre 8 e 6 deve resultar em 7
  @Test
  void deveCalcularMedia() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(6.0, 8.0);
    assertEquals(7.0, media);
  }

  @Test
  void deveReprovarMedia() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(6.0, 6.0);
    String resultado = aluno.classificar(media);
    assertEquals("Reprovado", resultado);
  }

  @Test
  void deveAprovarMedia() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(8.0, 6.0);
    String resultado = aluno.classificar(media);
    assertEquals("Aprovado", resultado);
  }

  // teste de particionamento de classse
  // // 6.9, 7.0, 7.1

  @Test
  void deveReprovarMaiorNotaPossivel() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = 6.9;
    String resultado = aluno.classificar(media);
    assertEquals("Reprovado", resultado);
  }

  @Test
  void deveAprovarMenorNotaPossivel() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = 7.0;
    String resultado = aluno.classificar(media);
    assertEquals("Aprovado", resultado);
  }

  @Test
  void deveAprovarAcimaMenorPossivel() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = 7.1;
    String resultado = aluno.classificar(media);
    assertEquals("Aprovado", resultado);
  }

  // duas notas iguais
  @Test
  void mediaDuasNotasIguais() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(6.0, 6.0);
    assertEquals(6, media);
  }

  // duas notas diferentes
  @Test
  void mediaDuasNotasDiferentes() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(9.0, 7.0);
    assertEquals(8, media);
  }

  // como verificar notas decimais
  @Test
  void mediaDuasNotasDecimais() {
    ResultadoAluno aluno = new ResultadoAluno();
    double media = aluno.calcularMedia(8.4, 8.3);
    assertEquals(8.35, media);
  }

  // quais sao os extremos validos do dominio do desempenho
  // 4.99, 5, 5.01, 6.99, 7, 7.01, 8.99, 9, 9.01
  @Test
  void testarDesempenhoInsuficiente() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Insuficiente", aluno.classificarDesempenho(4.99));
  }

  @Test
  void testarDesempenhoRegular1() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Insuficiente", aluno.classificarDesempenho(5));
  }

  // assertEquals("Regular", aluno.classificarDesempenho(5.01));
  @Test
  void testarDesempenhoRegular2() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Regular", aluno.classificarDesempenho(5.01));
  }

  @Test
  void testarDesempenhoRegular3() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Regular", aluno.classificarDesempenho(6.99));
  }

  @Test
  void testarDesempenhoBom1() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(7));
  }

  @Test
  void testarDesempenhoBom2() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(7.01));
  }

  @Test
  void testarDesempenhoBom3() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Bom", aluno.classificarDesempenho(8.99));
  }

  @Test
  void testarDesempenhoExcelente1() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(9));
  }

  @Test
  void testarDesempenhoExcelente2() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(9.01));
  }

  @Test
  void testarDesempenhoExcelente3() {
    ResultadoAluno aluno = new ResultadoAluno();
    assertEquals("Excelente", aluno.classificarDesempenho(10));
  }

}
