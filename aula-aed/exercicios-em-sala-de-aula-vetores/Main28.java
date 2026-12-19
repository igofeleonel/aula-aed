import java.util.Scanner;

public class Main28 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }

    public static int[] obterIndices(int[] v, int valor_buscar) {
        int cont = 0;

        for (int idx = 0; idx < v.length; idx++) {
            if (v[idx] == valor_buscar) {
                cont++;
            }
        }

        int[] resultado = new int[cont];
        int idx_resultado = 0;

        for (int idx = 0; idx < v.length; idx++) {
            if (v[idx] == valor_buscar) {
                resultado[idx_resultado] = idx;
                idx_resultado++;
            }
        }
        return resultado;
    }

    public static void imprimirTeste(int[] subVetor, int valor_buscar) {
        int[] res = obterIndices(subVetor, valor_buscar);

        System.out.print("[");
        for (int idx = 0; idx < res.length; idx++) {
            System.out.print(res[idx]);
            if (idx < res.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {
        int[] v1 = { 1, 2, 3, 4, 5, 4, 3, 2, 1 };
        imprimirTeste(v1, 3);

        int[] v2 = { 10, 20, 30, 40, 50, 40, 30, 20, 10 };
        imprimirTeste(v2, 50);

        int[] v3 = { 1, 2, 3, 4, 5, 4, 3, 2, 1 };
        imprimirTeste(v3, 10);

        int[] v4 = { 8, 8, 8, 8 };
        imprimirTeste(v4, 8);

        int[] v5 = { 3, 3, 3, 3, 3 };
        imprimirTeste(v5, 2);

        int[] v6 = {
                8, 8, 8, 8, 8, 3, 8, 8, 8, 8, 8, 8, 8,
                8, 8, 8, 8, 3, 8, 8, 3, 3, 3, 3, 3, 3, 8, 8
        };
        imprimirTeste(v6, 3);

        int[] v7 = {};
        imprimirTeste(v7, 2);
    }
} 