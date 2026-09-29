import java.util.Scanner;

public class Main16 {
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }

    public static void main(String[] args) {
        double[] qtde_vetor = alocarReais(5);

        System.out.print("[");
        for (int i = 0; i < qtde_vetor.length; i++) {
            System.out.print(qtde_vetor[i]);
            if (i < qtde_vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static double[] alocarReais(int quantidade) {
        return new double[quantidade];
    }
    
}
