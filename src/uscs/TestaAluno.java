package uscs;
public class TestaAluno {

    
    public static void main(String[] args) {
        // Criando os 3 alunos com o construtor completo
        Aluno aluno1 = new Aluno("Ana Souza", 31, 1234, 7.0, 3.0);
        Aluno aluno2 = new Aluno("Bia Nunes", 25, 5678, 3.0, 9.0);
        Aluno aluno3 = new Aluno("Paulo Santos", 45, 9876, 6.0, 8.0);

        // Imprimindo os dados
        aluno1.imprime();
        aluno2.imprime();
        aluno3.imprime();
        
    }
    
}
