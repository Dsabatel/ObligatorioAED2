package tads;

import dominio.CentroLogistico;
import dominio.TuplaDijkstra;

public interface GrafoCentroLogistico {

    boolean esLleno();

    boolean esVacio();

    void agregarCentroLogistico(CentroLogistico centro);

    boolean existeCentroLogistico(String codigo);

    void agregarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo);

    boolean existeConexion(String codigoOrigen, String codigoDestino);

    TuplaDijkstra dijkstra(String codigoOrigen, String codigoDestino, boolean b);
    Lista<CentroLogistico> bfsPorCantidadDeConexiones(String codigoOrigen, int cantidad);
}
