import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
        
class Pixel {
    int cor_vermelha;
    int cor_verde;
    int cor_azul;
}

class Imagem {
    String nome;
    String formato_imagem;
    int largura;
    int altura;
    Pixel[][] pixels_da_imagem;
}

public class Main {
    public static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Escolha uma imagem: ");
        System.out.println("1 - Mapa");
        System.out.println("2 - Dino ");
        System.out.println("3 - Bella");
        System.out.println("4 - Imagem escolhida: ");
        int opcao_da_imagem = entrada.nextInt();

        String nome_da_imagem = "";
        String caminho_da_imagem = "";

        switch (opcao_da_imagem) {
            case 1:
                nome_da_imagem = "mapa";
                caminho_da_imagem = "entradas/mapa_200x200.pbm";
                break;
            case 2:
                nome_da_imagem = "dino";
                caminho_da_imagem = "entradas/dino_400x400.pgm";
                break;
            case 3:
                nome_da_imagem = "bella";
                caminho_da_imagem = "entradas/bella_300x400.ppm";
                break;
            default:
                System.out.println("Opção inválida");
                return;
        }

        try {
            Scanner entradaLeitura = new Scanner(new FileReader(caminho_da_imagem));
            Imagem imagem = new Imagem();

            String formato_imagem = entradaLeitura.next();
            int largura_Imagem = entradaLeitura.nextInt();
            int altura_imagem = entradaLeitura.nextInt();

            if (formato_imagem.equals("P2") || formato_imagem.equals("P3")) {
                entradaLeitura.nextInt();
            }

            imagem.nome = nome_da_imagem;
            imagem.formato_imagem = formato_imagem;
            imagem.largura = largura_Imagem;
            imagem.altura = altura_imagem;
            imagem.pixels_da_imagem = new Pixel[altura_imagem][largura_Imagem];

            for (int l = 0; l < altura_imagem; l++) {
                for (int c = 0; c < largura_Imagem; c++) {
                    Pixel p = new Pixel();

                    if (formato_imagem.equals("P1") || formato_imagem.equals("P2")) {
                        int valor_do_pixel = entradaLeitura.nextInt();
                        p.cor_vermelha = valor_do_pixel;
                        p.cor_verde = valor_do_pixel;
                        p.cor_azul = valor_do_pixel;

                    } else if (formato_imagem.equals("P3")) {
                        p.cor_vermelha = entradaLeitura.nextInt();
                        p.cor_verde = entradaLeitura.nextInt();
                        p.cor_azul = entradaLeitura.nextInt();
                    }

                    imagem.pixels_da_imagem[l][c] = p;
                }
            }

            entradaLeitura.close();

            System.out.println("\nEscolha uma operacao:");
            System.out.println("1 - Rotacao");
            System.out.println("2 - Espelhamento horizontal");
            System.out.println("3 - Espelhamento vertical");
            System.out.println("4 - Operação escolhida: ");

            int opcao_escolha = entrada.nextInt();

            switch (opcao_escolha) {
                case 1:
                    Rotacionar90(imagem);
                    definirNomeClaturaDoArquivodeTexto(imagem, nome_da_imagem, "rotacao");
                    break;
                case 2:
                    EspalharHorizontal(imagem);
                    definirNomeClaturaDoArquivodeTexto(imagem, nome_da_imagem, "horizontal");
                    break;
                case 3:
                    EspalharVertical(imagem);
                    definirNomeClaturaDoArquivodeTexto(imagem, nome_da_imagem, "vertical");
                    break;
                default:
                    System.out.println("Opção invalida.");
            }

        } catch (IOException e) {
            System.out.println("Erro ao ler arquivo de imagem: " + e.getMessage());
        }
    }

    public static void Rotacionar90(Imagem imagem) {
        int n_linhas = imagem.altura;
        int n_colunas = imagem.largura;
        Pixel[][] matriz = new Pixel[n_colunas][n_linhas];

        for (int i = 0; i < n_linhas; i++) {
            for (int j = 0; j < n_colunas; j++) {
                matriz[j][n_linhas - 1 - i] = imagem.pixels_da_imagem[i][j];
            }
        }

        imagem.pixels_da_imagem = matriz;
        imagem.altura = n_colunas;
        imagem.largura = n_linhas;
    }

    public static void SalvarImagemdoArq(Imagem imagem, String nomeArquivo) {
        try (BufferedWriter imgArq = new BufferedWriter(new FileWriter(nomeArquivo))) {
            imgArq.write(imagem.formato_imagem);
            imgArq.newLine();

            imgArq.write(imagem.largura + " " + imagem.altura);
            imgArq.newLine();

            switch (imagem.formato_imagem) {
                case "P2":
                case "P3":
                    imgArq.write("255");
                    imgArq.newLine();
                    break;
                default:
                    throw new AssertionError();
            }

            // Percorre a matriz e escreve os pixels no arquivo
            for (int l = 0; l < imagem.altura; l++) {
                for (int c = 0; c < imagem.largura; c++) {
                    Pixel p = imagem.pixels_da_imagem[l][c];

                    switch (imagem.formato_imagem) {
                        case "P1":
                        case "P2":
                            imgArq.write(p.cor_vermelha + " ");
                            break;
                        case "P3":
                            imgArq.write(p.cor_vermelha + " " + p.cor_verde + " " + p.cor_azul + " ");
                            break;
                    }
                    imgArq.newLine();
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao salvar o arquivo: " + e.getMessage());
        }
    }

    public static void definirNomeClaturaDoArquivodeTexto(Imagem imagem, String nomeImg, String operacao) {
        String extensao = "";

        switch (imagem.formato_imagem) {
            case "P1":
                extensao = ".pbm";
                break;
            case "P2":
                extensao = ".pgm";
                break;
            case "P3":
                extensao = ".ppm";
                break;
            default:
                extensao = ".txt";
                break;
        }

        String arqFinal = "saida/" + nomeImg + "_" + operacao + extensao;
        SalvarImagemdoArq(imagem, arqFinal);
    }

    // Espalha a imagem horizontalmente
    public static void EspalharHorizontal(Imagem imagem) {
        int altura = imagem.altura;
        int largura = imagem.largura;
        Pixel[][] matriz_espalhada_horizontal = new Pixel[altura][largura];

        // Inverte as colunas da imagem
        for (int l = 0; l < altura; l++) {
            for (int c = 0; c < largura; c++) {

                // A posição das colunas é invertida para realizar.
                // A largura e a altura da imagem são invertidas.
                matriz_espalhada_horizontal[l][largura - 1 - c] = imagem.pixels_da_imagem[l][c];
            }
        }

        // Substitui a matriz original pela a mtriz espelhada
        imagem.pixels_da_imagem = matriz_espalhada_horizontal;
    }

    // Espalha a imagem verticamente.
    public static void EspalharVertical(Imagem imagem) {

        Pixel[][] matriz = new Pixel[imagem.altura][imagem.largura];

        for (int l = 0; l < imagem.altura; l++) {
            for (int c = 0; c < imagem.largura; c++) {
                matriz[imagem.altura - 1 - l][c] = imagem.pixels_da_imagem[l][c];
            }
        }
        imagem.pixels_da_imagem = matriz;
    }
}