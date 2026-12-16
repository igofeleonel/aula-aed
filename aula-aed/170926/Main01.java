import java.util.Scanner;

public class Main01 {
    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valores_inteiros;
        System.out.print(msg);
        valores_inteiros = entrada.nextInt();
        return valores_inteiros;
    }
    
    public static void main(String[] args) {
        int numeros[];
        int questao2[] = new int[5];

        for (int i = 0; i < questao2.length; i++) {
            System.out.println("Entre com o número " + (i + 1));
            questao2[i] = entrada.nextInt();
        }

        int maiorValor = Integer.MIN_VALUE;
        for (int i = 0; i < questao2.length; i++) {

            if (questao2[i] > maiorValor) {
                maiorValor = questao2[i];
            }
            System.out.println("O maior valor é: " + maiorValor);
        }
    }
}