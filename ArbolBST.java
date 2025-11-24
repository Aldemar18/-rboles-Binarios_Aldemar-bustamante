public class ArbolBST {
    Nodo raiz;

    public void insertar(int valor) {
        raiz = insertarRec(raiz, valor);
    }

    private Nodo insertarRec(Nodo nodo, int valor) {
        if (nodo == null) return new Nodo(valor);
        if (valor < nodo.valor) nodo.izquierda = insertarRec(nodo.izquierda, valor);
        else if (valor > nodo.valor) nodo.derecha = insertarRec(nodo.derecha, valor);
        return nodo;
    }
}
