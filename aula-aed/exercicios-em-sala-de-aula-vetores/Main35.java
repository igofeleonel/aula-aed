import java.util.Scanner;

public class Main35 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valores_inteiros;
        System.out.print(msg);
        valores_inteiros = entrada.nextInt();
        return valores_inteiros;
    }

    public static int[] filtrarMaiores(int[] vetor, int valor) {
        int cont = 0;

        for (int i=0; i < vetor.length; i++) {
            if (vetor[i] > valor) {
                cont++;
            }
        }

        int[] res = new int[cont];
        int idx_res = 0;

        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] > valor) {
                res[idx_res] = vetor[i];
                idx_res++;
            }
        }
        return res;
    }

}
