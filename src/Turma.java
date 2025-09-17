import java.util.Scanner;

public class Turma {
  private String nomeTurma;
  private String[] alunos;

  public Turma() {
    this.nomeTurma = "Sem Nome";
    this.alunos = new String[5];
  }

  public Turma(String nomeTurma, String[] alunos) {
    this.nomeTurma = nomeTurma;
    this.alunos = alunos;
  }

  public void imprimirTurma() {
    System.out.println("Turma: " + nomeTurma);
    System.out.println("Alunos:");
    for (String aluno : alunos) {
      if (aluno != null) System.out.println("- " + aluno);
    }
  }

  public int quantidadeAlunos() {
    int count = 0;
    for (String aluno : alunos) {
      if (aluno != null) count++;
    }
    return count;
  }

  public boolean buscarAluno() {
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite o nome do aluno a buscar: ");
    String nomeAluno = sc.nextLine();
    for (String aluno : alunos) {
      if (aluno != null && aluno.equalsIgnoreCase(nomeAluno)) return true;
    }
    return false;
  }
}
