package arbolNario;

public class ArbolNario {

    private NodoNario raiz;

    public ArbolNario(NodoNario raiz) {
        this.raiz = raiz;
    }

    public int obtenerAlturaMaxima() {
        return obtenerAlturaMaxima(raiz);
    }

    private int obtenerAlturaMaxima(NodoNario nodo) {
        if (nodo == null) {
            return 0;
        }

        int alturaMaxima = 0;

        for (NodoNario hijo : nodo.getHijos()) {
            int alturaHijo = obtenerAlturaMaxima(hijo);
            alturaMaxima = Math.max(alturaMaxima, alturaHijo);
        }

        return alturaMaxima + 1;
    }
}