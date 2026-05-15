package tads;

public interface ABB<T extends Comparable<T>> {
    void insertar(T dato);

    ResultadoBusquedaABB<T> buscar(T dato);

    Lista<T> aplanarAscendente();

    Lista<T> aplanarDescendente();
}
