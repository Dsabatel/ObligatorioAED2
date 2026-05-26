package dominio;

public class TuplaDijkstra {

    private int valor;
    private String camino;


    public TuplaDijkstra(int valor, String camino) {
        this.valor = valor;
        this.camino= camino;
    }

    public int getValor() {
        return valor;
    }

    public String getCamino() {
        return camino;
    }
}
