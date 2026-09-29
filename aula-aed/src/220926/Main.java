
import java.util.Scanner;

public class Main {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int valor_inteiro;
        System.out.print(msg);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }

    public static void main(String[] args) {
        int[] nota;
        int qtde_notas, soma_notas = 0;
        float media_turma;

        System.out.println("Quantos notas serao digitados?");
        qtde_notas = entrada.nextInt();
        nota = new int[qtde_notas];
                
        for (int i = 0; i < qtde_notas; i++) {
            nota[i] = entrada.nextInt();
            soma_notas += nota[i];
        }
        media_turma = (float) soma_notas / qtde_notas;

        for (int i = 0; i < qtde_notas; i++) {
            if (nota[i] >= media_turma) {
                System.out.println(nota[i]);
            }
        }
    }
}
