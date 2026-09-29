import java.util.Scanner;

public class Main06 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();

        return valor_inteiro;
    }
    
    public static void main(String[] args) {
        // variáveis
        String nome;
        int idade;
        double altura;
            
        // processamento
        System.out.println("Digite o seu nome: ");
        nome = entrada.nextLine();

        System.out.println("Digite a sua idade: ");
        idade = entrada.nextInt();

        System.out.println("Digite a sua altura: ");
        altura = entrada.nextDouble();

        // saída
        System.out.println("Nome: " + nome);

        System.out.println("Idade: " + idade);

        System.out.println("Altura: " + altura);
    }
}
