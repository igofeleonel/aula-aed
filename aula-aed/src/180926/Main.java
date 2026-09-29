import java.util.Scanner;

public class Main {

    public final static Scanner ler = new Scanner(System.in);

    public static void main(String[] args) {
        int num1;
        int num2;
        int resultado;

        num1 = ler.nextInt();
        num2 = ler.nextInt();

        resultado = num1 + num2;

        System.out.println(resultado);
    }
}
