class Endereco {
    String rua;
    int numero;
    String cidade;
    String cep;
    String estado;
}

class Pessoa {
    String nome;
    int idade;
    Endereco end = new Endereco();
        
    void print() {
        System.out.println(nome);
    }
}
        
public class Main {
    public static void main(String[] args) {
        int[] vn = new int[10];

        Pessoa aluno = new Pessoa();
        aluno.nome = "Darlon";
        aluno.idade = 42;
        aluno.end.rua = "Av das Pombas";
        aluno.end.numero = 2020;

        System.out.println(idade);
        aluno.print();
        System.out.println(aluno.nome + " tem " + aluno.idade + " anos e mora na " + aluno.end.rua + ", Nº "
                + aluno.end.numero + ".");

        Pessoa[] alunos = new Pessoa[10];
        for (int i = 0; i < alunos.length; i++) {
            alunos[i] = new Pessoa();
        }

        alunos[0].nome = "Igor Felipe";
    }       
}           