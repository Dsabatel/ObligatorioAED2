package tads;

public interface Cola<T> {

    void encolar(T dato);

    T desencolar();

    boolean esVacia();
}
