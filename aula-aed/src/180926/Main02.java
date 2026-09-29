import java.util.Scanner;

public class Main02 {
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        int num1;
        int num2;
        int num3;
        int resposta;

        num1 = entrada.nextInt();
        num2 = entrada.nextInt();
        num3 = entrada.nextInt();

        resposta = num1 + num2 + num3;
        
        System.out.println(resposta);
    }
}
