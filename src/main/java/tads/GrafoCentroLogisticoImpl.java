package tads;

import dominio.CentroLogistico;
import dominio.TuplaDijkstra;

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

    // PRE: existeVertice(codigoOrigen) && existeVertice(codigoDestino) && !existeConexion(codigoOrigen, codigoDestino)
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


    //DIJKSTRA: FUNCIONALIDADES 12 Y 13

    public TuplaDijkstra dijkstra (String cOrigen, String cDestino, boolean esDistancia) {


        int posOrigen= obtenerPos(cOrigen);

        int posDestino= obtenerPos(cDestino);

        //1 - Inicializar estructuras

        boolean[] visitados = new boolean [tope];
        int[] costos = new int[tope];
        CentroLogistico[] anteriores = new CentroLogistico[tope];

            //Inicializo posiciones del array de costos en MAX_VALUE
        for (int i = 0; i < tope; i++) {
            costos[i] = Integer.MAX_VALUE;
        }

        //2 - Marcar origen con distancia 0

        costos[posOrigen]=0;

        // 3- Loop x cant de vértices

        for (int i = 0; i < cantidad ; i++) {

            //3.1 - Obtener vertice no visitado de menor costo

            int pos=obtenerSiguienteVerticeNoVisitadoDeMenorCosto(costos, visitados);

                //Evalúo si existe un camino
            if(pos != -1){

            //3.2 - Visitarlo
                visitados[pos] = true;

            //3.3 - Evaluar si tengo que actualizar el costo de los adyacentes no visitados

                for (int j = 0; j < tope; j++) {

                    if (matAdy[pos][j].isExiste() && !visitados[j]){

                        //según busquemos costo mínimo por tiempo o distancia, será lo que sumemos
                        int costoASumar = esDistancia ? matAdy[pos][j].getDistancia(): matAdy[pos][j].getTiempo();

                        int costoNuevo= costos[pos] + costoASumar;

                        if(costoNuevo < costos[j]){
                            costos[j] =costoNuevo;
                            anteriores[j] = vertices[pos]; //el array es de centros log

                        }
                    }
                }
            }
        }

        // Si el costo al destino sigue siendo infinito, no hay camino posible
        if (costos[posDestino] == Integer.MAX_VALUE) {
            // Retornamos tupla flag
            return new TuplaDijkstra(-1, "");
        }

        // Si llegó acá, es porque hay camino.
        //ARMAMOS EL CAMINO DESDE DESTINO A ORIGEN

        //Usamos lista auxiliar
       Lista<CentroLogistico> lista = new ListaDesordenadaImpl<>();
        lista.agregar(obtenerCentroLogisticoXCodigo(cDestino));

        CentroLogistico clAux = anteriores[posDestino];
        int posAux=0;

        while (clAux != null){
            lista.agregar(clAux);
            posAux= obtenerPos(clAux.getCodigo());
            clAux=anteriores[posAux];

        }

        //Retornamos  tupla con los resultados
        return new TuplaDijkstra(costos[posDestino], lista.serializar("|"));
    }

    private CentroLogistico obtenerCentroLogisticoXCodigo(String codigo) {

        for (int i = 0; i < cantidad; i++) {

            if(vertices[i].getCodigo().equals(codigo)){

                return vertices[i];
            }
        }

        return null;
    }



    private int obtenerSiguienteVerticeNoVisitadoDeMenorCosto (int[] costos, boolean[] visitados){
        int pos = -1;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < tope; i++) {

            if(!visitados[i] && costos[i] < min){

                min = costos[i];
                pos = i;

            }
        }
        return pos;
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

            resultado.agregar(vertices[pos]);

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
