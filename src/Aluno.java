import java.util.Scanner;

public class Aluno {
  private String nome;
  private double[] notas;

  public Aluno() {
    this.nome = "Desconhecido";
    this.notas = new double[4];
    for (int i = 0; i < notas.length; i++) notas[i] = 0;
  }

  public Aluno(String nome, double[] notas) {
    this.nome = nome;
    this.notas = notas;
  }

  public void imprimirInformacoes() {
    System.out.println("Nome do aluno: " + nome);
    System.out.print("Notas: ");
    for (double nota : notas) {
      System.out.print(nota + " ");
    }
    System.out.println();
  }

  public double calcularMedia() {
    double soma = 0;
    for (double nota : notas) soma += nota;
    return soma / notas.length;
  }

  public boolean verificarNotaAprovacao() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite a nota mínima para aprovação: ");
    double valor = sc.nextDouble();
    for (double nota : notas) {
      if (nota < valor) return false;
    }
    return true;
  }
}
