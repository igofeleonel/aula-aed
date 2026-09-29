import java.util.Scanner;

public class Main02 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valores_inteiros;
        System.out.print(msg);
        valores_inteiros = entrada.nextInt();
        return valores_inteiros;
    }

    public static void main(String[] args) {
        int questao3[] = new int[10];

        for (int i = 0; i < questao3.length; i++) {

            System.out.println("Entre com o número " + (i + 1));
            questao3[i] = entrada.nextInt();
        }

        for (int i = questao3.length - 1; i >= 0; i--) {
            System.out.print(questao3[i] + " ");
        }

    }

}
