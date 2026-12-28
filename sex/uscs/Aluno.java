package uscs;
public class Aluno {
    // Atributos privados (encapsulamento)
    private String nome;
    private int idade;
    private int matricula;
    private double n1;
    private double n2;

    // Construtor padrão (default)
    public Aluno() {
    }

    // Construtor completo
    public Aluno(String nome, int idade, int matricula, double n1, double n2) {
        this.nome = nome;
        this.idade = idade;
        this.matricula = matricula;
        this.n1 = n1;
        this.n2 = n2;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public int getMatricula() {
        return matricula;
    }

    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public double getN1() {
        return n1;
    }

    public void setN1(double n1) {
        this.n1 = n1;
    }

    public double getN2() {
        return n2;
    }

    public void setN2(double n2) {
        this.n2 = n2;
    }

    // Método para calcular média e verificar aprovação
    public boolean aprovado() {
        double media = (n1 + n2) / 2;
        return media >= 6.0;
    }

    // Método para imprimir todos os dados
    public void imprime() {
        double media = (n1 + n2) / 2;

        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Nota 1: " + n1);
        System.out.println("Nota 2: " + n2);
        System.out.println("Média: " + media);

        if (aprovado()) {
            System.out.println("Situação: Aprovado");
        } else {
            System.out.println("Situação: Reprovado");
        }

        System.out.println("------------------------");
    }
}
