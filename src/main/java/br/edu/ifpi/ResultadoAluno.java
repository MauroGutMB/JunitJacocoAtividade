package br.edu.ifpi;

/** Exemplo didático: o chamador deve fornecer uma nota finita entre 0 e 10. */
public class ResultadoAluno {
  public String classificar(double nota) {
    if (nota >= 7.0) {
      return "Aprovado";
    }
    return "Reprovado";
  }

  public double calcularMedia(double nota1, double nota2) {
    // arredonda para duas casas decimais
    return Math.round((nota1 + nota2) / 2 * 100.0) / 100.0;
  }

  /** Faixas: [0,5) Insuficiente; [5,7) Regular; [7,9) Bom; [9,10] Excelente. */
  public String classificarDesempenho(double media) {
    if (media < 5) {
      return "Insuficiente";
    } else if (media < 7) {
      return "Regular";
    } else if (media < 9) {
      return "Bom";
    }
    return "Excelente";
  }

  /** Aprovado somente se média >= 7, frequência >= 75% e atividades entregues. */
  public boolean verificarAprovacao(double media, double frequencia, boolean atividadesEntregues) {
    return media >= 7.0 && frequencia >= 75.0 && atividadesEntregues;
  }
}
