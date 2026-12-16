import java.util.Scanner;
        
public class Main {             

    public final static Scanner tc = new Scanner(System.in);            

    public static void main(String[] args) {        
        // variáveis            
        int diag_maior = 0;         
        int diag_menor = 0;     
        int area = 0;       
        // entrada              
        diag_maior = tc.nextInt();      
        diag_menor = tc.nextInt();      
                
        // processamento
        area = diag_maior * diag_menor / 2;
        // saida
        System.out.println(area);
    }
}
