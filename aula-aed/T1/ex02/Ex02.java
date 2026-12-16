import java.util.Scanner;


public class Ex02 {
    public static Scanner entrada = new Scanner(System.in);

    public static double lerInteiro(String msg) {
        double valor_inteiro;
        System.out.println(msg);
        valor_inteiro = entrada.nextInt();
        return valor_inteiro;
    }
    
    public static void main(String[] args) {            
        // variáveis                 
         System.out.print("celsius: ");
        double celsius = entrada.nextDouble();          
                
        // processamento                   
        double fahrenheit = (celsius * 9.0 / 5.0) + 32;

        // Saída
        System.out.println("fahrenheit: " + fahrenheit);

        entrada.close();
    }
}