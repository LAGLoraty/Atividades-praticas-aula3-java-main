public class Exercicio2 {
  public static void main(String[] args) {

    int numero = 10;

    // Verifica se é par ou ímpar
    if (numero % 2 == 0) {
      System.out.println("Número é par");
    } else {
      System.out.println("Número é ímpar");
    }

    // Verifica se é positivo, negativo ou zero
    if (numero > 0) {
      System.out.println("Número é positivo");
    } else if (numero < 0) {
      System.out.println("Número é negativo");
    } else {
      System.out.println("Número é zero");
    }
  }
}
