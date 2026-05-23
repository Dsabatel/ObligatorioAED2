package tads;

public class ListaDesordenadaImpl<T> extends ListaImpl<T> {

    @Override
    public void agregar(T dato) {
        inicio = new Nodo<T>(dato, inicio);
        cantidad++;
    }

    @Override
    public T obtener(Object dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return aux.getDato();
            }
            aux = aux.getSig();
        }
        return null;
    }

    @Override
    public boolean existe(Object dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            if (aux.getDato().equals(dato)) {
                return true;
            }
            aux = aux.getSig();
        }
        return false;
    }

}
