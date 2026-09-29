public class Main {
    public static int[][] matrizSomaInt(int[][] A, int[][] B) {
        // Declaração da matriz e alocação da matriz
        int n_linhas = A.length;
        int n_colunas = B[0].length;

<<<<<<< HEAD
        // Declaração da matriz
        int[][] C = new int[n_linhas][n_colunas];

        // Preenchimento da linha e da coluna
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        // Retorna da matrizes
        return C;
    }

    public static float[][] matrizSomaFloat(float[][] A, float[][] B) {
        // Variáveis
        int n_linhas = A.length;
        int n_colunas = A[0].length;

        // Declaração da matriz e alocação
        float[][] C = new float[n_linhas][n_colunas];

        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }

        // Retorna da matriz
        return C;
    }

    // Exercise 20 (Multiplicação por escalar);
    public static int[][] matrizMultEscalarInt(int[][] M, int X) {

        int n_linhas = M.length;
        int n_colunas = M[0].length;

        int[][] A = new int[n_linhas][n_colunas];

        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                A[i][j] = M[i][j] * X;
            }
        }
        return A;
    }

    public static float[][] matrizMultEscalarFloat(float[][] M, float X) {
        // variáveis
        int n_linhas = M.length;
        int n_colunas = M[0].length;

        float[][] A = new float[n_linhas][n_colunas];

        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                A[i][j] = M[i][j] * X;
            }
        }
        return A;
    }
    // Fim Exercise 20 (Multiplicação por escalar);

    public static int[][] obterMatrizIdentidade(int ordem) {
        // Declaração da matriz e alocação da matriz
        int[][] matriz = new int[ordem][ordem];

        // Preenche a diagnoal principal
        for (int i = 0; i < ordem; i++) {
            matriz[i][i] = 1;
        }

        // Retorno da matriz
        return matriz;
    }

    public static int[][] obterMatrizComBordaUm(int n_linhas, int n_colunas) {
        // Declaração da matriz
        int[][] matriz;

        // Alocação da matriz
        matriz = new int[n_linhas][n_colunas];

        // Preenchimento dos valores
        for (int j = 0; j < n_colunas; j++) {
            // linha superior
            matriz[0][j] = 1;
            // linha inferior
            matriz[n_linhas - 1][j] = 1;
        }

        for (int i = 0; i < n_linhas; i++) {
            // coluna esquerda
            matriz[i][0] = 1;
            // coluna direita
            matriz[i][n_colunas - 1] = 1;
        }

        // Retorno da matriz
        return matriz;
    }

    public static int[][] multiplicarMatrizEscalar(int[][] A, int X) {
        // Variáveis
        int n_linhas = A.length;
        int n_colunas = A[0].length;
        int[][] C = new int[n_linhas][n_colunas];

        // Multiplica a matriz por um escalar
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                C[i][j] = A[i][j] * X;
            }
        }
        
        return C;
    }

    public static int[][] somarMatrizes(int[][] A, int[][] B) {
        // Variáveis
        int n_linhas = A.length;
        int n_colunas = A.length;
        int[][] C = new int[n_linhas][n_colunas];

        // Soma as Matrizes
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                C[i][j] = A[i][j] + B[i][j];
=======
    public static void mostrarMatriz(int[][] matriz) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = valor;
>>>>>>> c07559b08b76110d46b625cfbe360e109f42390d
            }
        }

        return C;
    }

    public static int[][] multiplicarMatrizes(int[][] A, int[][] B) {
        // Variáveis
        int n_linhas = A.length;
        int n_colunas = A[0].length;
        int[][] C = new int[n_linhas][n_colunas];

        // Multiplica as matrizes
        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                for (int k = 0; k < A[0].length; k++) {
                    C[i][j] = C[i][j] + A[i][k] * B[k][j];
                }
            }
        }
        return C;
    }

    public static void mostrarMatriz(int[][] matriz) {
        // Printa a matriz
        for (int i = 0; i < matriz.length; i++) {
            System.out.print("[");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j]);
                if (j < matriz[i].length - 1) {
                    System.out.print(" ");
                }
            }
            System.out.println("]");
        }
    }

<<<<<<< HEAD
    public static int[][] obterMatrizComBorda(int n_linhas, int n_colunas) {
=======

    public static int[][] obterMatrizIdentidade(int ordem)  {
        // Declaração da matriz e alocação da matriz
        int[][] matriz = new int[ordem][ordem];

        // Preenche a diagnoal principal
        for (int i = 0; i < ordem; i++) {
            matriz[i][i] = 1;
        }


        // Retorno da matriz
        return matriz;
    }

    public static int[][] obterMatrizComBordaUm(int n_linhas, int n_colunas ) {
>>>>>>> c07559b08b76110d46b625cfbe360e109f42390d
        // Declaração da matriz
        int[][] matriz;

        // Alocação da matriz
        matriz = new int[n_linhas][n_colunas];

        // Preenchimento dos valores
<<<<<<< HEAD
        for (int j = 0; j < n_colunas; j++) {
            matriz[0][j] = 1;
        }

=======
        for (int j=0; j < n_colunas; j++) {
            // linha superior 
            matriz[0][j] = 1;
            // linha inferior
            matriz[n_linhas-1][j] = 1;
        }

        for (int i = 0; i < n_linhas; i++) {
            // coluna esquerda
            matriz[i][0] = 1;
            // coluna direita
            matriz[i][n_colunas-1] =1;
        }

        return matriz;

    }

    public static  int[][] obterMatrizComBorda(int n_linhas, int n_colunas)  {
        // Declaração da matriz
        int[][] matriz;

        // Alocação da matriz
        matriz = new int[n_linhas][n_colunas];

        // Preenchimento dos valores
        for (int j=0; j < n_colunas; j++) {
            matriz[0][j] = 1;
        }


>>>>>>> c07559b08b76110d46b625cfbe360e109f42390d
        // Retorno da matriz
        return matriz;
    }

<<<<<<< HEAD
    public static void preencherMatriz(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
=======

    public static void preencherMatriz(int[][] matriz, int valor) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
>>>>>>> c07559b08b76110d46b625cfbe360e109f42390d
                matriz[i][j] = valor;
            }
        }
    }

    public static void main(String[] args) {
<<<<<<< HEAD
        // Declaração de matriz
        int[][] matriz_A = { { 1, 2 },
                { 3, 4 } };
        int[][] matriz_B = { { 5, 6 },
                { 7, 8 } };

        int[][] matriz_C; // Resultado de A + B
        int[][] matriz_D; // Resultado de A * escalar
        int[][] matriz_E; // Resultado de A * B
        int escalar = 5;
        // int escalar = 3 ;

        // matriz_C = somarMatrizes(matriz_A, matriz_B);
        // mostrarMatriz(matriz_C);

        // matriz_D = multiplicarMatrizEscalar(matriz_A, escalar);
        // mostrarMatriz(matriz_D);

        matriz_E = multiplicarMatrizes(matriz_A, matriz_B);
        mostrarMatriz(matriz_E);

        // Valor
        int valor = 45;
=======

        // Declaração de matriz
        int[][] m;

        int[][] matriz = new int[3][3];

        // Alocação da matriz
        // m = new int[4][9];
        // m = new int[7][1];
        // m = new int[8][12];
        m = new int[7][7];

        // Valor
        int valor = 45;

        // Preenche a matriz com valor
        preencherMatriz(matriz, 0);
        System.out.println("Matriz com valor fixo");
        // Mostrar a matriz
        mostrarMatriz(m);


        preencherMatriz(m, 10);
        mostrarMatriz(m);
>>>>>>> c07559b08b76110d46b625cfbe360e109f42390d
    }
}