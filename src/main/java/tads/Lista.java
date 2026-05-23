package tads;

public interface Lista<T> extends Iterable<T>{
    void agregar(T dato);

    boolean esVacia();

    int largo();

    void vaciar();

    T obtenerXIndice(int indice);

    T obtener(Object dato);

    boolean existe(Object dato);

    String serializar(String separador);
}
