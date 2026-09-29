import java.util.Scanner;

public class Main18 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem) {
        System.out.print(mensagem);
        return entrada.nextInt();
    }

    public static char[] alocarCaracteres(int qtde_elementos) {
        char[] vetor = new char[qtde_elementos];

        for (int i = 0; i < qtde_elementos; i++) {
            vetor[i] = '\0';
        }       
        return vetor;
    }

    public static void imprimirVetor(char[] vetor) {
        System.out.print("[");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print("'\\0'");
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
    
    public static void main(String[] args) {
        int qtde_tam = lerInteiro("");

        char[] resultado = alocarCaracteres(qtde_tam);

        System.out.println("");
        imprimirVetor(resultado);
    }
}
