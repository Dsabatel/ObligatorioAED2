package tads;

import java.util.Iterator;

public abstract class ListaImpl<T> implements Lista<T> {

    protected Nodo<T> inicio;
    protected int cantidad;

    public Nodo<T> getInicio() {
        return inicio;
    }

    @Override
    public abstract void agregar(T dato);

    @Override
    public boolean esVacia() {
        return inicio == null;
    }

    @Override
    public int largo() {
        return cantidad;
    }

    @Override
    public void vaciar() {
        inicio = null;
        cantidad = 0;
    }

    @Override
    public T obtenerXIndice(int indice) {
        int cantAux = 0;
        Nodo<T> aux = inicio;
        while (cantAux < indice) {
            aux = aux.getSig();
            cantAux++;
        }
        return aux.getDato();
    }

    @Override
    public abstract T obtener(Object dato);

    @Override
    public abstract boolean existe(Object dato);

    @Override
    public String serializar(String separador) {
        if (esVacia()) {
            return "";
        }
        StringBuilder resp = new StringBuilder();
        Nodo<T> aux = inicio;
        while (aux.getSig() != null) {
            resp.append(aux.getDato());
            resp.append(separador);
            aux = aux.getSig();
        }
        resp.append(aux.getDato());
        return resp.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Nodo<T> aux = inicio;
            @Override
            public boolean hasNext() {
                return aux != null;
            }
            @Override
            public T next() {
                T dato = aux.getDato();
                aux = aux.getSig();
                return dato;
            }
        };
    }



    protected class Nodo<T> {

        private T dato;
        private Nodo<T> sig;

        public Nodo(T dato) {
            this.dato = dato;
        }

        public Nodo(T dato, Nodo<T> sig) {
            this.dato = dato;
            this.sig = sig;
        }

        public T getDato() {
            return dato;
        }

        public Nodo<T> getSig() {
            return sig;
        }


        public void setSig(Nodo<T> sig) {
            this.sig = sig;
        }

    }
}
