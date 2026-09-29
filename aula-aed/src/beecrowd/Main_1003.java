import java.util.Scanner;

public class Main_1003 {
                
    public static Scanner entrada = new Scanner(System.in);
    
    public static void main(String[] args) {
        // variáveis
        int A = 0;
        int B = 0;
        int soma = 0;
        // entrada
        A = entrada.nextInt();
        B = entrada.nextInt();

        // processamento
        soma = A + B;
        // saída
        System.out.println(soma);
    }
}
