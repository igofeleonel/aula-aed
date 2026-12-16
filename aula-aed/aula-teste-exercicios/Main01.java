import java.util.Scanner;


public class Main01 {
    public static Scanner teclado = new Scanner(System.in);

    public static int lerInteiro() {
        int valor_inteiro;
        System.out.println("Digite um valor");
        valor_inteiro = teclado.nextInt();
        return valor_inteiro;
    }   
        
    public static void main(String[] args) {
        // Variáveis        
        int numero, numero_quadrado;        

        // Entrada              
        numero = lerInteiro();

        // Processamento
        numero_quadrado = numero * numero;

        // Saída
        System.out.println(numero_quadrado);
    }
}