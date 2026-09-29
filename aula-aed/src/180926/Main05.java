import java.util.Scanner;

public class Main05 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();

        return valor_inteiro;
    }

    public static void main(String[] args) {
        // variáveis
        int idade = 0;
        int valor;

        System.out.println("Digite a sua idade? ");

        idade = entrada.nextInt();

        // saída
        System.out.println("A sua idade é essa:" + idade);
    }

}
