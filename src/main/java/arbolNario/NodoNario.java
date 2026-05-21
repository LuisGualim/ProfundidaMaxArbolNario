package arbolNario;

import java.util.ArrayList;
import java.util.List;

public class NodoNario {

    private int valor;
    private List<NodoNario> hijos;

    public NodoNario(int valor) {
        this.valor = valor;
        this.hijos = new ArrayList<>();
    }

    public int getValor() {
        return valor;
    }

    public List<NodoNario> getHijos() {
        return hijos;
    }

    public void agregarHijo(NodoNario hijo) {
        this.hijos.add(hijo);
    }
}