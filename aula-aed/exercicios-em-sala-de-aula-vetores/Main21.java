import java.util.Scanner;

public class Main21 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem) {
        int valor_inteiro;
        System.out.print(mensagem);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }
    
    public static int[] copiar(int[] valor_v) {
        int[] novo_vetor = new int[valor_v.length];

        for (int i = 0; i < valor_v.length; i++) {
            novo_vetor[i] = valor_v[i];
        }

        return novo_vetor;
    }

    public static boolean[] copiar(boolean[] valor_v) {
        boolean[] novo_vetor = new boolean[valor_v.length];

        for (int i = 0; i < valor_v.length; i++) {
            novo_vetor[i] = valor_v[i];
        }

        return novo_vetor;
    }

    public static double[] copiar(double[] vetor_v) {
        double[] novo_vetor = new double[vetor_v.length];

        for (int i = 0; i < vetor_v.length; i++) {
            novo_vetor[i] = vetor_v[i];
        }

        return novo_vetor;
    }

    public static void main(String[] agrs) {
        int qtde_tam = lerInteiro("");
        int[] vetor_v = new int[qtde_tam];

        for (int i = 0; i < vetor_v.length; i++) {
            vetor_v[i] = lerInteiro("");
        }
                
        int[] copia = copiar(vetor_v);

        System.out.print("[");
        for (int i = 0; i < vetor_v.length; i++) {
            System.out.print(vetor_v[i]);
            if (i < vetor_v.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
        
        System.out.print("[");
        for (int i = 0; i < copia.length; i++) {
            System.out.print(copia[i]);
            if (i < copia.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }       
}