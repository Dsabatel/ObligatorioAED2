package sistema;

import dominio.*;
import interfaz.*;
import tads.*;

public class ImplementacionSistema implements Sistema {
    // Hugo Lavecchia - 284244
    // Diego Sabatel - 307487

    // Estructuras
    ABB<Mercaderia> mercaderiasXId;
    ABB<WrapperMercaderia> mercaderiasXCodigo;
    ABB<Mercaderia>[] mercaderiasXCategoria;
    GrafoCentroLogistico grafoCentroLogistico;

    //01- Inicializar sistema
    @Override
    public Retorno inicializarSistema(int maxCentros) {
        if (maxCentros <= 3) {
            return Retorno.error1("maxCentros debe ser mayor que 3.");
        }
        mercaderiasXId = new ABBImpl<>();
        mercaderiasXCodigo = new ABBImpl<>();
        mercaderiasXCategoria = (ABB<Mercaderia>[]) new ABB[5];
        for (int i = 0; i < 5; i++) {
            mercaderiasXCategoria[i] = new ABBImpl<>();
        }
        grafoCentroLogistico = new GrafoCentroLogisticoImpl(maxCentros, true);
        return Retorno.ok();
    }

    //02- Registrar mercadería
    @Override
    public Retorno registrarMercaderia(String id, String codigo, String descripcion, boolean fragil, Categoria categoria) {
        if (!parametrosValidos(id, codigo, descripcion) || categoria == null) {
            return Retorno.error1("Parámetro inválido.");
        }
        if (!codigoValido(codigo)) {
            return Retorno.error2("Formato de código inválido.");
        }
        if (buscarMercaderiaConId(id).getElemento() != null) {
            return Retorno.error3("Ya existe una mercadería con este identificador.");
        }
        if (buscarMercaderiaConCodigo(codigo).getElemento() != null) {
            return Retorno.error4("Ya existe una mercadería con este código.");
        }
        agregarMercaderiaAEstructuras(id, codigo, descripcion, fragil, categoria);
        return Retorno.ok();
    }

    private void agregarMercaderiaAEstructuras(String id, String codigo, String descripcion, boolean fragil, Categoria categoria) {
        Mercaderia m = new Mercaderia(id, codigo, descripcion, fragil, categoria);
        mercaderiasXId.insertar(m);
        WrapperMercaderia w = new WrapperMercaderia(m);
        mercaderiasXCodigo.insertar(w);
        mercaderiasXCategoria[m.getCategoria().getIndice()].insertar(m);
    }

    private ResultadoBusquedaABB<WrapperMercaderia> buscarMercaderiaConCodigo(String codigo) {
        Mercaderia m = new Mercaderia(null, codigo, null, false, null);
        WrapperMercaderia wm = new WrapperMercaderia(m);
        return mercaderiasXCodigo.buscar(wm);
    }

    private ResultadoBusquedaABB<Mercaderia> buscarMercaderiaConId(String id) {
        Mercaderia m = new Mercaderia(id, null, null, false, null);
        return mercaderiasXId.buscar(m);
    }

    private boolean codigoValido(String codigo) {
        return codigo.matches("[A-Z]{2}-\\d{3}-[A-Z0-9]{6}");
    }

    private boolean parametrosValidos(String... datos) {
        for (String dato : datos) {
            if (dato == null || dato.isBlank()) {
                return false;
            }
        }
        return true;
    }

    //03- Buscar mercadería por ID
    @Override
    public Retorno buscarMercaderiaPorId(String id) {
        if(!parametrosValidos(id)){
            return Retorno.error1("Parámetro inválido.");
        }
        ResultadoBusquedaABB<Mercaderia> resultado = this.buscarMercaderiaConId(id);
        if (resultado.getElemento() == null) {
            return Retorno.error2("No existe una mercadería con ese ID.");
        }
        return Retorno.ok(resultado.getCantidadVisitados(), resultado.getElemento().toString());
    }

    //04- Listar mercaderias por id ascendente
    @Override
    public Retorno listarMercaderiasPorIdAscendente() {

        return Retorno.ok(mercaderiasXId.aplanarAscendente().serializar("|"));

    }

    //05- Listar mercaderias por id descendente
    @Override
    public Retorno listarMercaderiasPorIdDescendente() {

        return Retorno.ok(mercaderiasXId.aplanarDescendente().serializar("|"));
    }

    //06- Buscar mercaderia por código
    @Override
    public Retorno buscarMercaderiaPorCodigo(String codigo) {

        if(!parametrosValidos(codigo)){

            return Retorno.error1("Parámetro inválido.");
        }

        ResultadoBusquedaABB<WrapperMercaderia> resultado = this.buscarMercaderiaConCodigo(codigo);
        if (resultado.getElemento() == null) {
            return Retorno.error2("No existe una mercadería con ese código.");
        }
        return Retorno.ok(resultado.getCantidadVisitados(), resultado.getElemento().toString());

    }
    //07- Listar mercaderias por código asc
    @Override
    public Retorno listarMercaderiasPorCodigoAscendente() {

        return Retorno.ok(mercaderiasXCodigo.aplanarAscendente().serializar("|"));
    }

    //08- Listar mercaderias por categoria
    @Override
    public Retorno listarMercaderiasPorCategoria(Categoria unaCategoria) {

        //Obtengo el abb de mercaderias de la categoría del array
        ABB<Mercaderia> abbMercDeCat= mercaderiasXCategoria[unaCategoria.getIndice()];

       return Retorno.ok(abbMercDeCat.aplanarAscendente().serializar("|"));

    }

    //09- Registrar centro logístico
    @Override
    public Retorno registrarCentroLogistico(String codigo, String nombre, String departamento, String direccion) {
        if(grafoCentroLogistico.esLleno()) {
            return Retorno.error1("No se admiten más centros logísticos.");
        }
        if(!parametrosValidos(codigo, nombre, departamento, direccion)) {
            return Retorno.error2("Parámetros inválidos.");
        }
        if(grafoCentroLogistico.existeCentroLogistico(codigo)) {
            return Retorno.error3("Ya existe un centro logístico con ese código.");
        }
        agregarCentroLogistico(codigo, nombre, departamento, direccion);
        return Retorno.ok();
    }

    private void agregarCentroLogistico(String codigo, String nombre, String departamento, String direccion) {
        CentroLogistico cl = new CentroLogistico(codigo, nombre, departamento, direccion);
        grafoCentroLogistico.agregarCentroLogistico(cl);
    }

    //10- Registrar conexión
    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        if(!parametrosValidos(codigoOrigen, codigoDestino)) {
            return Retorno.error1("Parámetros inválidos.");
        }
        if(!grafoCentroLogistico.existeCentroLogistico(codigoOrigen)) {
            return Retorno.error2("No existe centro logístico de origen.");
        }
        if(!grafoCentroLogistico.existeCentroLogistico(codigoDestino)) {
            return Retorno.error3("No existe centro logístico de destino.");
        }
        if(distancia <= 0) {
            return Retorno.error4("Distancia inválida.");
        }
        if(tiempo <= 0) {
            return Retorno.error5("Tiempo inválido.");
        }
        if(grafoCentroLogistico.existeConexion(codigoOrigen, codigoDestino)) {
            return Retorno.error6("Ya existe una conexión.");
        }
        grafoCentroLogistico.agregarConexion(codigoOrigen, codigoDestino, distancia, tiempo);
        return Retorno.ok();
    }

    //11- Red de centros logísticos por cantidad de conexiones
    @Override
    public Retorno redCentrosPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        if(cantidad < 0) {
            return Retorno.error1("Cantidad no puede ser menor que cero.");
        }
        if(!parametrosValidos(codigoOrigen)) {
            return Retorno.error2("Código de origen inválido.");
        }
        if(!grafoCentroLogistico.existeCentroLogistico(codigoOrigen)) {
            return Retorno.error3("Centro logístico no válido.");
        }
        return Retorno.ok(grafoCentroLogistico.bfsPorCantidadDeConexiones(codigoOrigen, cantidad).serializar("|"));
    }
    //12- Viaje de costo mínimo en distancia
    @Override
    public Retorno viajeCostoMinimoDistancia(String codigoOrigen, String codigoDestino) {

        if(!parametrosValidos(codigoOrigen)){

            return Retorno.error1("Parámetro codigoOrigen inválido.");
        }

        if(!parametrosValidos(codigoDestino)){

            return Retorno.error1("Parámetro codigoDestino inválido.");
        }

        if(!grafoCentroLogistico.existeCentroLogistico(codigoOrigen)){

            return Retorno.error2("No existe el centro logístico de origen.");
        }

        if(!grafoCentroLogistico.existeCentroLogistico(codigoDestino)){

            return Retorno.error3("No existe el centro logístico de destino.");
        }

        TuplaDijkstra tuplaRet= grafoCentroLogistico.dijkstra(codigoOrigen, codigoDestino, true);

        if (tuplaRet.getValor()== -1){

            return Retorno.error4("No existe camino entre el origen y el destino.");

        }


        return Retorno.ok(tuplaRet.getValor(), tuplaRet.getCamino());
    }



    //13- Viaje de costo mínimo en tiempo
    @Override
    public Retorno viajeCostoMinimoTiempo(String codigoOrigen, String codigoDestino) {

        if(!parametrosValidos(codigoOrigen)){

            return Retorno.error1("Parámetro codigoOrigen inválido.");
        }

        if(!parametrosValidos(codigoDestino)){

            return Retorno.error1("Parámetro codigoDestino inválido.");
        }

        if(!grafoCentroLogistico.existeCentroLogistico(codigoOrigen)){

            return Retorno.error2("No existe el centro logístico de origen.");
        }

        if(!grafoCentroLogistico.existeCentroLogistico(codigoDestino)){

            return Retorno.error3("No existe el centro logístico de destino.");
        }

        TuplaDijkstra tuplaRet= grafoCentroLogistico.dijkstra(codigoOrigen, codigoDestino, false);

        if (tuplaRet.getValor()== -1){

            return Retorno.error4("No existe camino entre el origen y el destino.");

        }


        return Retorno.ok(tuplaRet.getValor(), tuplaRet.getCamino());

    }
}
