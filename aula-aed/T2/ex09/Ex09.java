import java.util.Scanner;

public class Ex09 {

    public static Scanner entrada = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        int InteiroPositivo;
        System.out.print(msg);
        InteiroPositivo = entrada.nextInt();
        return InteiroPositivo;
    }
        
    public static void main(String[] agrs) {
        int x, y;
        int n;

        x = lerInteiro("");
        y = lerInteiro("");

        for (n = x; n <= y; n++) {
            if (ePerfeito(n)) {
                System.out.println(n);
            }
        }
    }

    public static boolean ePerfeito(int x) {
        int somaDivisores = 0;

        // Otimização: Vai até x/2 porque nenhum número tem divisor maior que sua metade matmático 
        for (int i = 1; i <= (x / 2); i++) {
            if (x % i == 0) {
                somaDivisores = somaDivisores + i;
            }           
        }                
        return (x == somaDivisores);            
    }              
}   