class No {
    int valor;
    No prox;
}

class Lista {
    No inicio;
}

public class Main {
    public static void mostrarLista(Lista l) {
        No atual;
        No novo = l.inicio;

        atual = l.inicio;

        while (atual != null) {
            System.out.println(atual.valor);
            atual = atual.prox;
        }
    }

    public static void adicionarNaLista(Lista l, int x) {
        No novo = new No();
        novo.valor = x;
        novo.prox = null;

        // Caso a lista não tenha nenhum elemento
        if (l.inicio == null) {
            // Adicionar o novo elemento como o primeiro da lista
            l.inicio = novo;
        } else {
            // Percorre a lista até encontrar o último elemento
            No atual = l.inicio;
            while (atual.prox != null) {
                atual = atual.prox;
            }

            // Adicionar após o último elemento da lista
            atual.prox = novo;
        }
    }

    public static void removerDaLista(Lista l, int pos) {
        No atual;
        int pos_count = 0;
            
        atual = l.inicio;
        while (pos_count < pos - 1) {
            atual = atual.prox;
            pos_count++;
        }

        atual.prox = atual.prox.prox;
    }

    public static void main(String[] args) {

        Lista lista;
        No novo;
        No atual;

        lista = new Lista();
        adicionarNaLista(lista, 15);
        adicionarNaLista(lista, 18);
        adicionarNaLista(lista, 97);
        adicionarNaLista(lista, 34);
        adicionarNaLista(lista, 6);
        adicionarNaLista(lista, 28);
        adicionarNaLista(lista, 61);

        mostrarLista(lista);

        novo = new No();
        novo.valor = 15;

        lista.inicio = novo;

        atual = novo;
        novo = new No();
        novo.valor = 18;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 97;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 34;
        atual.prox = novo;

        atual = novo;
        novo = new No();
        novo.valor = 6;
        atual.prox = novo;

        adicionarNaLista(lista, 28);

        // System.out.println(lista.inicio.valor);
        // System.out.println(lista.inicio.prox.valor);
        // System.out.println(lista.inicio.prox.prox.valor);
        // System.out.println(lista.inicio.prox.prox.prox.valor);
        // System.out.println(lista.inicio.prox.prox.prox.prox.valor);

        mostrarLista(lista);

        System.out.println("###########");
        System.out.println("Removendo 2º item da lista");

        removerDaLista(lista, 2);

        mostrarLista(lista); // Mostrar normal de novo

    }
}
