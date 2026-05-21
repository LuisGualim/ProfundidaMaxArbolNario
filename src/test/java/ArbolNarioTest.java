import arbolNario.ArbolNario;
import arbolNario.NodoNario;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ArbolNarioTest {

    @Test
    public void RetornarCeroCuandoArbolEstaVacio() {
        ArbolNario arbol = new ArbolNario(null);

        assertEquals(0, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void RetornarUnoCuandoSoloTieneRaiz() {
        NodoNario raiz = new NodoNario(1);
        ArbolNario arbol = new ArbolNario(raiz);

        assertEquals(1, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void RetornarAlturaDosCuandoRaizTieneHijos() {
        NodoNario raiz = new NodoNario(1);
        raiz.agregarHijo(new NodoNario(2));
        raiz.agregarHijo(new NodoNario(3));
        raiz.agregarHijo(new NodoNario(4));

        ArbolNario arbol = new ArbolNario(raiz);

        assertEquals(2, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarAlturaMaximaCuatro() {
        NodoNario raiz = new NodoNario(1);

        NodoNario nodo2 = new NodoNario(2);
        NodoNario nodo3 = new NodoNario(3);
        NodoNario nodo4 = new NodoNario(4);

        NodoNario nodo5 = new NodoNario(5);
        NodoNario nodo6 = new NodoNario(6);
        NodoNario nodo7 = new NodoNario(7);

        raiz.agregarHijo(nodo2);
        raiz.agregarHijo(nodo3);
        raiz.agregarHijo(nodo4);

        nodo2.agregarHijo(nodo5);
        nodo2.agregarHijo(nodo6);

        nodo5.agregarHijo(nodo7);

        ArbolNario arbol = new ArbolNario(raiz);

        assertEquals(4, arbol.obtenerAlturaMaxima());
    }

    @Test
    public void deberiaRetornarAlturaMaximaCinco() {
        NodoNario raiz = new NodoNario(1);

        NodoNario nodo2 = new NodoNario(2);
        NodoNario nodo3 = new NodoNario(3);
        NodoNario nodo4 = new NodoNario(4);
        NodoNario nodo5 = new NodoNario(5);

        raiz.agregarHijo(nodo2);
        nodo2.agregarHijo(nodo3);
        nodo3.agregarHijo(nodo4);
        nodo4.agregarHijo(nodo5);

        ArbolNario arbol = new ArbolNario(raiz);

        assertEquals(5, arbol.obtenerAlturaMaxima());
    }
}