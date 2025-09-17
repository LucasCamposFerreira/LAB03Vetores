public class Main {
    public static void main(String[] args) {

        System.out.println("===== Exercício 1 =====");
        double[] notas = {8.0, 7.5, 9.0, 6.5};
        Aluno aluno = new Aluno("Lucas", notas);
        aluno.imprimirInformacoes();
        System.out.println("Média: " + aluno.calcularMedia());
        System.out.println("Todas as notas >= valor informado? " + aluno.verificarNotaAprovacao());

        System.out.println("---------------------------");

        System.out.println("===== Exercício 2 =====");
        String[] nomesAlunos = {"Ana", "Bruno", null, "Carla", "Diego"};
        Turma turma = new Turma("3º Ano A", nomesAlunos);
        turma.imprimirTurma();
        System.out.println("Quantidade de alunos: " + turma.quantidadeAlunos());
        System.out.println("Aluno informado está na turma? " + turma.buscarAluno());

        System.out.println("---------------------------");

        System.out.println("===== Exercício 3 =====");
        String[] livros = {"Java Básico", "POO em Java", null, "Estruturas de Dados", "SQL Avançado"};
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central", livros);
        biblioteca.imprimirLivros();
        System.out.println("Total de livros disponíveis: " + biblioteca.contarLivrosDisponiveis());
        System.out.println("Livro informado está disponível? " + biblioteca.verificarDisponibilidade());

        System.out.println("---------------------------");

        System.out.println("===== Exercício 4 =====");
        String[] funcionarios = {"João", "Maria", "Carlos", null, "Fernanda"};
        Empresa empresa = new Empresa("Tech Solutions", funcionarios);
        empresa.imprimirFuncionarios();
        System.out.println("Total de funcionários: " + empresa.contarFuncionarios());
        System.out.println("Funcionário informado trabalha na empresa? " + empresa.verificarFuncionario());

        System.out.println("---------------------------");

        System.out.println("===== Exercício 5 =====");
        int[] quantidades = {10, 5, 0, 20, 15};
        Estoque estoque = new Estoque("Mouse USB", quantidades);
        estoque.imprimirEstoque();
        System.out.println("Total em estoque: " + estoque.calcularTotalEstoque());
        System.out.println("Existe lote acima do valor informado? " + estoque.verificarDisponibilidade());
    }
}
