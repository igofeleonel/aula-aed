import java.util.Scanner;

public class Main01 {

    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        // variáveis
        int raio = 0;
        int area = 0;
        // entrada
        raio = entrada.nextInt();
        // processamento
        area = 3 * (raio * raio);
        // saída
        System.out.println(area);
    }

}
