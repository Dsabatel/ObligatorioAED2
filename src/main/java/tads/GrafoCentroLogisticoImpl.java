package tads;

import dominio.CentroLogistico;

public class GrafoCentroLogisticoImpl implements GrafoCentroLogistico {

    private int tope;
    private int cantidad;
    private CentroLogistico[] vertices;
    private Conexion[][] matAdy;

    public GrafoCentroLogisticoImpl(int unTope, boolean esDirigido) {
        tope = unTope;
        cantidad = 0;
        vertices = new CentroLogistico[tope];
        matAdy = new Conexion[tope][tope];
        if (esDirigido) {
            for (int i = 0; i < tope; i++) {
                for (int j = 0; j < tope; j++) {
                    matAdy[i][j] = new Conexion();
                }
            }
        } else {
            for (int i = 0; i < tope; i++) {
                for (int j = i; j < tope; j++) {
                    matAdy[i][j] = new Conexion();
                    matAdy[j][i] = matAdy[i][j];
                }
            }
        }
    }

    public boolean esLleno() {
        return cantidad == tope;
    }

    public boolean esVacio() {
        return cantidad == 0;
    }

    // PRE: !esLleno()
    private int obtenerPosLibre() {
        for (int i = 0; i < tope; i++) {
            if (vertices[i] == null) {
                return i;
            }
        }
        return -1;
    }

    private int obtenerPos(String codigo) {
        for (int i = 0; i < tope; i++) {
            if (vertices[i] != null && codigo.equals(vertices[i].getCodigo())) {
                return i;
            }
        }
        return -1;
    }

    // PRE: !esLleno() && !existeVertice(centro.getCodigo())
    public void agregarCentroLogistico(CentroLogistico centro) {
        int pos = obtenerPosLibre();
        vertices[pos] = centro;
        cantidad++;
    }

    public boolean existeCentroLogistico(String codigo) {
        return obtenerPos(codigo) != -1;
    }

    // PRE: existeVertice(codigoOrigen) && existeVertice(codigoDestino) && !existeArista(codigoOrigen, codigoDestino)
    public void agregarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        int posOrigen = obtenerPos(codigoOrigen);
        int posDestino = obtenerPos(codigoDestino);
        matAdy[posOrigen][posDestino].setExiste(true);
        matAdy[posOrigen][posDestino].setDistancia(distancia);
        matAdy[posOrigen][posDestino].setTiempo(tiempo);
    }

    // PRE: existeVertice(codigoOrigen) && existeVertice(codigoDestino)
    public boolean existeConexion(String codigoOrigen, String codigoDestino) {
        int posOrigen = obtenerPos(codigoOrigen);
        int posDestino = obtenerPos(codigoDestino);
        return matAdy[posOrigen][posDestino].isExiste();
    }

    public Lista<CentroLogistico> bfsPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        int inicio = obtenerPos(codigoOrigen);
        boolean[] visitados = new boolean[tope];
        Lista<CentroLogistico> resultado = new ListaOrdenadaImpl<>();

        Cola<TuplaBFS> cola = new ColaImpl<>();
        cola.encolar(new TuplaBFS(inicio, 0));
        visitados[inicio] = true;

        while (!cola.esVacia()) {
            TuplaBFS tupla = cola.desencolar();
            int pos = tupla.getPos();
            int nivel = tupla.getNivel();

            if (pos != inicio) {
                resultado.agregar(vertices[pos]);
            }

            if (nivel < cantidad) {
                for (int j = 0; j < tope; j++) {
                    if (matAdy[pos][j].isExiste() && !visitados[j]) {
                        visitados[j] = true;
                        cola.encolar(new TuplaBFS(j, nivel + 1));
                    }
                }
            }
        }
        return resultado;
    }
}
