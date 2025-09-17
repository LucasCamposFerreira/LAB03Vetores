import java.util.Scanner;

public class Empresa {
  private String nome;
  private String[] funcionarios;

  public Empresa() {
    this.nome = "Empresa Desconhecida";
    this.funcionarios = new String[8];
  }

  public Empresa(String nome, String[] funcionarios) {
    this.nome = nome;
    this.funcionarios = funcionarios;
  }

  public void imprimirFuncionarios() {
    System.out.println("Empresa: " + nome);
    System.out.println("Funcionários:");
    for (String funcionario : funcionarios) {
      if (funcionario != null) System.out.println("- " + funcionario);
    }
  }

  public int contarFuncionarios() {
    int count = 0;
    for (String funcionario : funcionarios) {
      if (funcionario != null) count++;
    }
    return count;
  }

  public boolean verificarFuncionario() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite o nome do funcionário a buscar: ");
    String nomeFuncionario = sc.nextLine();
    for (String funcionario : funcionarios) {
      if (funcionario != null && funcionario.equalsIgnoreCase(nomeFuncionario)) return true;
    }
    return false;
  }
}
