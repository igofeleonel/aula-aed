import java.util.Scanner;

public class Main {

    public static String substituir(String s, char antigo, char novo) {
        // TODO: implemente a substituição de caracteres aqui
        String palavra = "";
        char letra;

        for (int i = 0; i < s.length(); i++) {
            letra = s.charAt(i);
            if (letra == antigo) {
                palavra = palavra + novo;
            } else {
                palavra = palavra + letra;
            }
        }

        return palavra;
    }
            
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        char antigo = sc.nextLine().charAt(0);
        char novo = sc.nextLine().charAt(0);

        String resultado = substituir(s, antigo, novo);

        System.out.println(resultado);
    }
}
