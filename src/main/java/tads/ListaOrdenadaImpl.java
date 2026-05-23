package tads;

public class ListaOrdenadaImpl<T extends Comparable<T>> extends ListaImpl<T> {

    @Override
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<T>(dato);
        if (inicio == null || dato.compareTo(inicio.getDato()) <= 0) {
            nuevo.setSig(inicio);
            inicio = nuevo;
        } else {
            Nodo<T> aux = inicio;
            while (aux.getSig() != null && dato.compareTo(aux.getSig().getDato()) > 0) {
                aux = aux.getSig();
            }
            nuevo.setSig(aux.getSig());
            aux.setSig(nuevo);
        }
        cantidad++;
    }

    @Override
    public T obtener(Object dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            T elemento = aux.getDato();
            if (elemento.equals(dato)) {
                return elemento;
            }
            if (elemento.compareTo((T) dato) > 0) {
                return null;
            }
            aux = aux.getSig();
        }
        return null;
    }

    @Override
    public boolean existe(Object dato) {
        Nodo<T> aux = inicio;
        while (aux != null) {
            T elemento = aux.getDato();
            if (elemento.equals(dato)) {
                return true;
            }
            if (elemento.compareTo((T) dato) > 0) {
                return false;
            }
            aux = aux.getSig();
        }
        return false;
    }
}
