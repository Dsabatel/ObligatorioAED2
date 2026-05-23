package tads;

public class ABBImpl<T extends Comparable<T>> implements ABB<T> {
    private NodoABB<T> raiz;

    @Override
    public void insertar(T dato) {
        if (raiz == null) {
            raiz = new NodoABB<>(dato);
        } else {
            insertar(dato, raiz);
        }
    }

    private void insertar(T datoAInsertar, NodoABB<T> nodo) {
        if (nodo.dato.compareTo(datoAInsertar) > 0) {
            if (nodo.izq == null) {
                nodo.izq = new NodoABB<>(datoAInsertar);
            } else {
                insertar(datoAInsertar, nodo.izq);
            }
        } else {
            if (nodo.der == null) {
                nodo.der = new NodoABB<>(datoAInsertar);
            } else {
                insertar(datoAInsertar, nodo.der);
            }
        }
    }

    @Override
    public ResultadoBusquedaABB<T> buscar(T dato) {
        ResultadoBusquedaABB<T> retorno = new ResultadoBusquedaABB<>();
        buscar(dato, raiz, retorno);
        return retorno;
    }

    private void buscar(T datoABuscar, NodoABB<T> nodo, ResultadoBusquedaABB<T> retorno) {
        if (nodo == null) {
            return;
        }
        retorno.incrementarCantidadVisitados();
        int comparacion = nodo.dato.compareTo(datoABuscar);
        if (comparacion == 0) {
            retorno.setElemento(nodo.dato);
        } else if (comparacion > 0) {
            buscar(datoABuscar, nodo.izq, retorno);
        } else {
            buscar(datoABuscar, nodo.der, retorno);
        }
    }

    @Override
    public Lista<T> aplanarAscendente() {
        Lista<T> lista = new ListaDesordenadaImpl<>();
        aplanarAscendente(raiz, lista);
        return lista;
    }

    private void aplanarAscendente(NodoABB<T> nodo, Lista<T> lista) {
        if (nodo != null) {
            aplanarAscendente(nodo.der, lista);
            lista.agregar(nodo.dato );
            aplanarAscendente(nodo.izq, lista);
        }
    }

    @Override
    public Lista<T> aplanarDescendente() {
        Lista<T> lista = new ListaDesordenadaImpl<>();
        aplanarDescendente(raiz, lista);
        return lista;
    }

    private void aplanarDescendente(NodoABB<T> nodo, Lista<T> lista) {
        if (nodo != null) {
            aplanarDescendente(nodo.izq, lista);
            lista.agregar(nodo.dato);
            aplanarDescendente(nodo.der, lista);
        }
    }

    private class NodoABB<T> {
        private T dato;
        private NodoABB<T> izq;
        private NodoABB<T> der;

        public NodoABB(T dato) {
            this.dato = dato;
        }
    }
}
