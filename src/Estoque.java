import java.util.Scanner;

public class Estoque {
  private String produto;
  private int[] quantidades;

  public Estoque() {
    this.produto = "Produto Desconhecido";
    this.quantidades = new int[5];
    for (int i = 0; i < quantidades.length; i++) quantidades[i] = 0;
  }

  public Estoque(String produto, int[] quantidades) {
    this.produto = produto;
    this.quantidades = quantidades;
  }

  public void imprimirEstoque() {
    System.out.println("Produto: " + produto);
    System.out.print("Quantidades por lote: ");
    for (int q : quantidades) {
      System.out.print(q + " ");
    }
    System.out.println();
  }

  public int calcularTotalEstoque() {
    int total = 0;
    for (int q : quantidades) total += q;
    return total;
  }

  public boolean verificarDisponibilidade() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite a quantidade mínima para verificar disponibilidade: ");
    int quantidadeMinima = sc.nextInt();
    for (int q : quantidades) {
      if (q > quantidadeMinima) return true;
    }
    return false;
  }
}
