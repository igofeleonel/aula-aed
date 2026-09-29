import java.util.Scanner;

public class Ex08 {

    public static Scanner entrada = new Scanner(System.in);

    public static int InteiroPositivo(String mensagem) {
        int InteiroPositivo;
        System.out.print(mensagem);
        InteiroPositivo = entrada.nextInt();
        return InteiroPositivo;
    }

    public static void main(String[] args) {
        int n;

        n = InteiroPositivo("");

        // Ele controla as linhas
        for (int i = 1; i <= n; i++) {
            // Controla as colunas
            for (int ImprimirMatriz = 1; ImprimirMatriz <= n; ImprimirMatriz++) {
                obterBordaMatrizQuadrada(i, ImprimirMatriz, n);
            }
            // Quebra de linha
            System.out.println();
        }
    }

    public static int obterBordasImprimir(int i, int j, int n) {
        // Preciso descobrir qual é a menor distânica entre a posição atual e as quatro
        // bordas da matriz
        int menor = Math.min(i, j); // distância até a borda da esquerda;
        menor = Math.min(menor, n - i + 1); // distância até a borda de baixo
        menor = Math.min(menor, n - j + 1); // distância até a borda da direita
        
        return menor;
    }

    public static void obterBordaMatrizQuadrada(int i, int j, int n) {
        int menor = obterBordasImprimir(i, j, n);
        System.out.print(menor + " ");
    }
}