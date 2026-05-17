package sistema;

import dominio.*;
import interfaz.*;
import tads.*;

import java.util.Iterator;

public class ImplementacionSistema implements Sistema {
    // Estructuras
    ABB<Mercaderia> mercaderiasXId;
    ABB<WrapperMercaderia> mercaderiasXCodigo;
    ABB<Mercaderia>[] mercaderiasXCategoria;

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
        return Retorno.ok();
    }

    @Override
    public Retorno registrarMercaderia(String id, String codigo, String descripcion, boolean fragil, Categoria categoria) {
        if (!parametrosValidos(id, codigo, descripcion) || categoria == null) {
            return Retorno.error1("Parámetro inválido");
        }
        if (!codigoValido(codigo)) {
            return Retorno.error2("Formato de código inválido");
        }
        if (buscarMercaderiaConId(id) != null) {
            return Retorno.error3("Ya existe una mercadería con este identificador.");
        }
        if (buscarMercaderiaConCodigo(codigo) != null) {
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

    private Mercaderia buscarMercaderiaConCodigo(String codigo) {
        Mercaderia m = new Mercaderia(null, codigo, null, false, null);
        WrapperMercaderia wm = new WrapperMercaderia(m);
        ResultadoBusquedaABB<WrapperMercaderia> resultado = mercaderiasXCodigo.buscar(wm);
        if (resultado.getElemento() == null) return null;
        return resultado.getElemento().getMercaderia();
    }

    private Mercaderia buscarMercaderiaConId(String id) {
        Mercaderia m = new Mercaderia(id, null, null, false, null);
        ResultadoBusquedaABB<Mercaderia> resultado = mercaderiasXId.buscar(m);
        return resultado.getElemento();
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

    @Override
    public Retorno buscarMercaderiaPorId(String id) {
        return Retorno.noImplementada();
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

            return Retorno.error1("Parámetro inválido");
        }

        Mercaderia mDummy = new Mercaderia(null, codigo, null, false, null);
        WrapperMercaderia wm = new WrapperMercaderia(mDummy);
        ResultadoBusquedaABB<WrapperMercaderia> resultado = mercaderiasXCodigo.buscar(wm);
        if (resultado.getElemento() == null) {
            return Retorno.error2("No existe una mercadería con ese código");
        }
        return Retorno.ok(resultado.getCantidadVisitados(), resultado.getElemento().getMercaderia().toString());

    }
    //07- Listar mercaderias por código asc
    @Override
    public Retorno listarMercaderiasPorCodigoAscendente() {

        Lista<WrapperMercaderia> listaWrappers= mercaderiasXCodigo.aplanarAscendente();

        //Uso iterator para recorrer la lista de wrappers y armar el string de mercaderias
        Iterator<WrapperMercaderia> it = listaWrappers.iterator();

        StringBuilder resp = new StringBuilder();

        while (it.hasNext()) {
            resp.append(it.next().getMercaderia().toString());
            resp.append("|");
        }
        //Elimino el último separador, si hay mercaderías
        if(resp.length()>0) {
           resp.deleteCharAt(resp.length() - 1);
        }

        //Retorno un string
        return Retorno.ok(resp.toString());
    }

    //08- Listar mercaderias por categoria
    @Override
    public Retorno listarMercaderiasPorCategoria(Categoria unaCategoria) {

        //Obtengo el abb de mercaderias de la categoría del array
        ABBImpl<Mercaderia> abbMercDeCat= (ABBImpl<Mercaderia>) mercaderiasXCategoria[unaCategoria.getIndice()];

       return Retorno.ok(abbMercDeCat.aplanarAscendente().serializar("|"));

    }

    @Override
    public Retorno registrarCentroLogistico(String codigo, String nombre, String departamento, String direccion) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno registrarConexion(String codigoOrigen, String codigoDestino, int distancia, int tiempo) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno redCentrosPorCantidadDeConexiones(String codigoOrigen, int cantidad) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno viajeCostoMinimoDistancia(String codigoOrigen, String codigoDestino) {
        return Retorno.noImplementada();
    }

    @Override
    public Retorno viajeCostoMinimoTiempo(String codigoOrigen, String codigoDestino) {
        return Retorno.noImplementada();
    }
}
