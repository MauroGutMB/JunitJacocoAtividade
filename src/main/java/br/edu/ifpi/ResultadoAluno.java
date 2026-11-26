package br.edu.ifpi;

import java.lang.Math;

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

  public String classificarDesempenho(double media){
    if(media <= 5)
      return "Insuficiente";
    
    else if(media <= 6.99)
      return "Regular";
    
    else if(media <= 8.99)
      return "Bom";
    
    return "Excelente";
  }


}
