package tads;

public class ColaImpl<T> implements Cola<T>{

    private NodoCola<T> inicio;
    private NodoCola<T> fin;
    private int largo;

    public ColaImpl() {}

    public void encolar(T dato) {
        if (this.inicio == null) {
            inicio = new NodoCola<>(dato);
            fin = inicio;
        } else {
            fin.setSig(new NodoCola<>(dato));
            fin = fin.getSig();
        }
        this.largo++;
    }

    // Pre: !esVacia()
    public T desencolar() {
        T dato = this.inicio.getDato();
        inicio = inicio.getSig();
        this.largo--;
        if (this.inicio == null) {
            fin = null;
        }
        return dato;
    }

    public boolean esVacia() {
        return this.largo == 0;
    }

    private static class NodoCola<T> {
        private T dato;
        private NodoCola<T> sig;

        public NodoCola(T dato) {
            this.dato = dato;
        }

        public T getDato() {
            return dato;
        }

        public NodoCola<T> getSig() {
            return sig;
        }

        public void setSig(NodoCola<T> sig) {
            this.sig = sig;
        }
    }
}
