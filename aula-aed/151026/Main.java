import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static Scanner entrada = new Scanner(System.in);
    public static LinkedList<String> lista = new LinkedList<>();

    public static void inserir() {
        String nome;
        System.out.println("Nome: ");
        nome = entrada.next();
        lista.add(nome);
    }

    public static void remover() {
        String nome;
        int posicao_remover;
        System.out.println("Nome: ");
        nome = entrada.next();

        posicao_remover = lista.indexOf(nome);
        lista.remove(posicao_remover);
    }

    public static void main(String[] args) {

        int opcao = -1;

        while (opcao != 0) {
            System.out.println("Escolha: ");
            System.out.println("1: Inserir");
            System.out.println("2: Remover");
            System.out.println("3: Mostrar");
            System.out.println("0: Sair");

            opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    inserir();
                    break;
                case 2:         
                    remover();
                    break;
                case 3:
                    System.out.println(lista);
                    break;
                case 0:         
                    break;
                default:
                    System.out.println("Opção inválida. Digite novamente");
            }
        }
        
    }
}
