import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
        
class CacaaoTesouro {
    int linha_destino;
    int coluna_destino;
}

public class Main {
    public static Scanner entrada = new Scanner(System.in);
        
    public static void main(String[] args) {

        System.out.println("Digite as dimensões do mapa ");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("cacaaotesouro/entradas/mapa.txt"))) {
            // Leitura de linhas, colunas, linha inicial e coluna inicial
            int L = entrada.nextInt();
            int C = entrada.nextInt();
            int I = entrada.nextInt();
            int J = entrada.nextInt();
            writer.write(L + " " + C + " " + I + " " + J);

            writer.newLine();

            boolean[][] esta_visitando = new boolean[L][C];
            CacaaoTesouro[][] matriz = new CacaaoTesouro[L][C];

            for (int i = 0; i < L; i++) {
                for (int j = 0; j < C; j++) {
                    matriz[i][j] = new CacaaoTesouro();
                    int proxima_linha = entrada.nextInt();
                    int proxima_coluna = entrada.nextInt();

                    matriz[i][j].linha_destino = proxima_linha;
                    matriz[i][j].coluna_destino = proxima_coluna;

                    writer.write(proxima_linha + " " + proxima_coluna + " ");
                }
                writer.newLine();
            }

            System.out.println("\nCaminho percorrido:");
            int proxima_linha = I;
            int proxima_coluna = J;

            while (true) {
                System.out.println(proxima_linha + "," + proxima_coluna);
                CacaaoTesouro mapa_coluna = matriz[proxima_linha][proxima_coluna];

                if (esta_visitando[proxima_linha][proxima_coluna]) {
                    int linha_destino = mapa_coluna.linha_destino;
                    int coluna_destino = mapa_coluna.coluna_destino;
                    System.out.println(linha_destino + "," + coluna_destino);
                    System.out.println("O tesouro está nas coordenadas " + linha_destino + "," + coluna_destino + ".");
                    break;      
                }       

                esta_visitando[proxima_linha][proxima_coluna] = true;

                int linha_destino = mapa_coluna.linha_destino;
                int coluna_destino = mapa_coluna.coluna_destino;

                proxima_linha = linha_destino;
                proxima_coluna = coluna_destino;
            }           
        } catch (IOException e) {
            System.err.println("Erro ao gravar o arquivo " + e.getMessage());
        }
        entrada.close();
    }
}