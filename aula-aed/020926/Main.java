public class Main {
    public static int[][] matrizPermutacaoLinhasInt(int[][] A, int idx_linha01, int idx_linha02) {
        int n_colunas = A[0].length;
                
        for (int j = 0; j < n_colunas; j++) {
            int temp = A[idx_linha01][j];
            A[idx_linha01][j] = A[idx_linha02][j];
            A[idx_linha02][j] = temp;
        }

        return A;
    }

    public static float[][] matrizPermutacaoLinhasFloat(float[][] A, int idx_linha01, int idx_linha02) {
        int n_colunas = A[0].length;

        for (int j = 0; j < n_colunas; j++) {
            float temp = A[idx_linha01][j];
            A[idx_linha01][j] = A[idx_linha02][j];
            A[idx_linha02][j] = temp;
        }

        return A;
    }

    public static int[][] matrizPermutacaoColunasInt(int[][] A, int idx_coluna01, int idx_coluna02) {
        int n_linhas = A.length;

        for (int i = 0; i < n_linhas; i++) {
            int temp = A[i][idx_coluna01];
            A[i][idx_coluna01] = A[i][idx_coluna02];
            A[i][idx_coluna02] = temp;
        }

        return A;
    }

    public static float[][] matrizPermutacaoColunasFloat(float[][] A, int idx_coluna01, int idx_coluna02) {
        int n_linhas = A.length;

        for (int i = 0; i < n_linhas; i++) {
            float temp = A[i][idx_coluna01];
            A[i][idx_coluna01] = A[i][idx_coluna02];
            A[i][idx_coluna02] = temp;
        }

        return A;
    }

    public static int[][] matrizTransporInt(int[][] A) {
        int a = A.length;
        int b = A[0].length;

        int[][] AT = new int[b][a];

        for (int i = 0; i < AT.length; i++) {
            for (int j = 0; j < AT[i].length; j++) {
                AT[i][j] = A[j][i];
            }
        }

        return AT;
    }

    public static float[][] matrizTransporFloat(float[][] A) {
        int a = A.length;
        int b = A[0].length;

        float[][] AT = new float[b][a];

        for (int i = 0; i < AT.length; i++) {
            for (int j = 0; j < AT[i].length; j++) {
                AT[i][j] = A[j][i];
            }
        }

        return AT;
    }

    public static boolean[][] matrizTransporBool(boolean[][] A) {
        int a = A.length;
        int b = A[0].length;

        boolean[][] AT = new boolean[b][a];

        for (int i = 0; i < AT.length; i++) {
            for (int j = 0; j < AT[i].length; j++) {
                AT[i][j] = A[j][i];
            }
        }   

        return AT;
    }

    public static void main(String[] args) {

        int[][] matriz_A = {
                { 1, 2, 3 },
                { 4, 5, 6 }
        };
        
        int[][] AT = matrizTransporInt(matriz_A);

        System.out.println("");

        for (int i = 0; i < AT.length; i++) {
            for (int j = 0; j < AT[i].length; j++) {
                System.out.print(AT[i][j] + " ");
            }

            System.out.println();
        }
    }
}
