import java.util.Scanner;

public class Main17 {
    public static Scanner entrada = new Scanner(System.in);

    public static boolean lerLogico(String msg) {
        System.out.print(msg);
        return entrada.nextBoolean();
    }

    public static void imprimirVetor(boolean[] vetor) {
        System.out.print("[");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print(vetor[i]);
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static boolean[] alocarLogicos(int qtde) {
        int i = 0;
        boolean[] vetor = new boolean[qtde];

        for (i = 0; i < qtde; i++) {
            vetor[i] = false;
        }

        return vetor;
    }

    public static void main(String[] args) {
        boolean[] resultado = alocarLogicos(5);
        imprimirVetor(resultado);

        boolean[] qtde_resultado = alocarLogicos(0);
        imprimirVetor(qtde_resultado);
    }
}
