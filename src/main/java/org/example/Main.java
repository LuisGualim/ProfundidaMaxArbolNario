package org.example;

import arbolNario.ArbolNario;
import arbolNario.NodoNario;

public class Main {

    public static void main(String[] args) {

        NodoNario raiz = new NodoNario(1);

        NodoNario nodo2 = new NodoNario(2);
        NodoNario nodo3 = new NodoNario(3);
        NodoNario nodo4 = new NodoNario(4);

        NodoNario nodo5 = new NodoNario(5);
        NodoNario nodo6 = new NodoNario(6);
        NodoNario nodo7 = new NodoNario(7);
        NodoNario nodo8 = new NodoNario(8);
        NodoNario nodo9 = new NodoNario(9);

        raiz.agregarHijo(nodo2);
        raiz.agregarHijo(nodo3);
        raiz.agregarHijo(nodo4);

        nodo2.agregarHijo(nodo5);
        nodo2.agregarHijo(nodo6);

        nodo5.agregarHijo(nodo7);
        nodo5.agregarHijo(nodo8);

        nodo7.agregarHijo(nodo9);

        ArbolNario arbol = new ArbolNario(raiz);

        System.out.println("La altura máxima del árbol n-ario es: "
                + arbol.obtenerAlturaMaxima());
    }
}