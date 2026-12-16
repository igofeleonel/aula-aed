import java.util.Scanner;

public class Main14 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }
    
    public static void main(String[] args) {
        int[] numeros_inteiros = new int[20];

        for (int i = 0; i < numeros_inteiros.length;) {
            int valor = entrada.nextInt();
            System.out.println("Digite o " + (i + 1) + "º número (0 a 100): ");

            if (valor < 0 || valor > 100) {
                System.out.println("Valor inválido! Digite apenas números de 0 a 100.");
                break;
            }

            boolean digitado = false;

            for (int j = 0; j < i; j++) {
                if (numeros_inteiros[i] == valor) {
                    digitado = true;
                    break;
                }
            }

            if (digitado) {
                System.out.println("Valor já digitado. Tente outro!");
            } else {
                numeros_inteiros[i] = valor;
                i++;
            }
        }

        System.out.println("\nOs 20 números distintos digitados foram: ");
        for (int i = 0; i < numeros_inteiros.length; i++) {
            System.out.print(numeros_inteiros[i] + " ");
        }
    }

}
