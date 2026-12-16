import java.util.Scanner;

public class Main {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valores_inteiros;
        System.out.print(msg);
        valores_inteiros = entrada.nextInt();
        return valores_inteiros;
    }

    public static void main(String[] args) {
        int numeros[];
        numeros = new int[5];
                
        for (int i = 0; i < 5; i++) {
            System.out.println("Entre com o número " + (i + 1));
            numeros[i] = entrada.nextInt();
        }

        for (int i = 0; i < 5; i++) {
            if (numeros[i] % 2 == 0) {
                System.out.println(numeros[i]);
            }
        }
    }
}