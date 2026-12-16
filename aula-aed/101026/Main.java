import java.util.LinkedList;
            
public class Main {         
    public static void main(String[] args) {
        LinkedList<String> lista = new LinkedList<>();

        lista.add("A");
        lista.add("B");
        lista.add("C");
        System.out.println("Após acrescentar: " + lista);

        lista.add(1, "X");
        System.out.println("Após inserir(1, X): " + lista);

        lista.remove(2);
        System.out.println("Após remover(2) " + lista);

        int indice = lista.indexOf("X");
        System.out.println("buscar(X): índice = " + indice);

        String valor = lista.get(1);
        System.out.println("obter(1): " + valor);

        lista.set(1, "Z");
        System.out.println("Após atualizar(1, Z): " + lista);
    }
}
