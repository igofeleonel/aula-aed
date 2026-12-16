import java.util.Scanner;

public class Main_1004 {

    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        // variáveis
        int produto = 0;
        int valor1 = 0;     
        int valor2 = 0;         
        // entrada
        valor1 = entrada.nextInt();
        valor2 = entrada.nextInt();

        // processamento
        produto = valor1 * valor2;

        // saida
        System.out.println("PROD = " + produto);
    }

}
