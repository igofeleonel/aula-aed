import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static Scanner entrada = new Scanner(System.in);
    public static LinkedList<String> lista = new LinkedList<>();
        
    public static void main(String[] args) {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n--- MENU DE OPERAÇÕES ---");
            System.out.println("1. Inserir no final ");
            System.out.println("2. Inserir no início");
            System.out.println("3. Inserir no meio (por índice)");
            System.out.println("4. Remover do final");
            System.out.println("5. Remover do início");
            System.out.println("6. Remover do meio (por índice)");
            System.out.println("7. Acessar por índice");
            System.out.println("8. Buscar por valor");
            System.out.println("9. Mostrar lista completa");
            System.out.println("0. Sair");
            System.out.println("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o elemento para o final: ");
                    String elemento_final = entrada.nextLine();
                    lista.addLast(elemento_final);
                    System.out.println("Inserido com sucesso!");
                    break;

                case 2:
                    System.out.println("Digite o elemento para o início: ");
                    String elemento_inicio = entrada.nextLine();
                    lista.addFirst(elemento_inicio);
                    System.out.println("Inserido com sucesso!");
                    break;

                case 3:
                    System.out.println("Digite o índice de inserção: ");
                    int idx_inserir = entrada.nextInt();
                    entrada.nextLine();

                    if (idx_inserir >= 0 && idx_inserir <= lista.size()) {
                        System.out.println("Digite o elemento: ");
                        String elemento_meio = entrada.nextLine();
                        lista.add(idx_inserir, elemento_meio);
                        System.out.println("Inserido com sucesso!");
                    } else {
                        System.out.println("Índice inválido! Deve ser entre 0 e " + lista.size());
                    }
                break; 
            }
        }
    }
}
