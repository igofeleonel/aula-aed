import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void ciclo() {
        try {
            // 1. abertura
            FileWriter arq = new FileWriter("dados.txt", true);
            // 2. manipulação
            for (int i = 0; i < 30; i++) {
                arq.write("" + i + "\n");
            }
            // 3. Fechamento
            arq.close();
        } catch (IOException e) {
            System.err.print("Erro no arquivo");
        }
    }

    public static void lerArquivo() {
        try {
            FileReader arquivo = new FileReader("dados.txt");
            Scanner entrada = new Scanner(arquivo);
                
            int valor;

            while (entrada.hasNext()) {
                valor = entrada.nextInt();
                System.out.println("Valor lido: " + valor);
            }

            entrada.close();

        } catch (Exception e) {
            System.err.println("Erro no arquivo");
        }
    }

    public static void main(String[] args) {
        ciclo();
    }
}