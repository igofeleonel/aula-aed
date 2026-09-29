import java.util.Scanner;

public class Main01 {

    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int num1;
        int num2;
        int resposta;

        num1 = entrada.nextInt();
        num2 = entrada.nextInt();

        resposta = num1 - num2;

        System.out.println(resposta);
    }
}
