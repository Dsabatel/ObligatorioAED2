package tads;

public class ResultadoBusquedaABB<T> {

    private T elemento;
    private int cantidadVisitados;

    public ResultadoBusquedaABB() {
        this.elemento = null;
        this.cantidadVisitados = 0;
    }

    public T getElemento() {
        return elemento;
    }

    public void setElemento(T elemento) {
        this.elemento = elemento;
    }

    public int getCantidadVisitados() {
        return cantidadVisitados;
    }

    public void incrementarCantidadVisitados() {
        this.cantidadVisitados++;
    }
}
