import java.util.Scanner;

public class Main19 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String mensagem) {
        int valor_inteiro;
        System.out.print(mensagem);
        valor_inteiro = entrada.nextInt();

        return valor_inteiro;
    }

    public static String[] alocarCadeiasDeCaracteres(int quantidade) {
        String[] vetor = new String[quantidade];

        for (int i = 0; i < quantidade; i++) {
            vetor[i] = "";
        }

        return vetor;
    }

    public static void imprimirVetor(String[] vetor) {
        System.out.print("[");
        for (int i = 0; i < vetor.length; i++) {
            System.out.print("\"" + vetor[i] + "\"");
            if (i < vetor.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public static void main(String[] args) {

        String[] teste = alocarCadeiasDeCaracteres(5);
        imprimirVetor(teste);

        String[] alocar = alocarCadeiasDeCaracteres(10);
        imprimirVetor(alocar);

        String[] cadeiasDeStrings = alocarCadeiasDeCaracteres(0);
        imprimirVetor(cadeiasDeStrings);
    }
}