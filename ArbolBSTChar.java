public class ArbolBSTChar {
    NodoChar raiz;

    public void insertar(char valor) {
        raiz = insertarRec(raiz, valor);
    }

    private NodoChar insertarRec(NodoChar nodo, char valor) {
        if (nodo == null) return new NodoChar(valor);
        if (valor < nodo.valor) nodo.izquierda = insertarRec(nodo.izquierda, valor);
        else if (valor > nodo.valor) nodo.derecha = insertarRec(nodo.derecha, valor);
        return nodo;
    }
}
