import java.util.Scanner;

public class Main04 {
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        // variáveis
        int valor1_maca;
        int valor2_banana;
        int resultado;

        // entrada
        valor1_maca = entrada.nextInt();
        valor2_banana = entrada.nextInt();

        // precessamento
        resultado = valor1_maca + valor2_banana;

        // saida
        System.out.println(resultado);
    }
}
