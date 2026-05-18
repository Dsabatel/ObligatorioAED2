
package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test03BuscarMercaderiaPorId {
    private Retorno retorno;
    private final Sistema s = new ImplementacionSistema();

    @BeforeEach
    public void setUp() {
        s.inicializarSistema(10);

        // Registramos tres mercaderías con ids válidos
        s.registrarMercaderia("COD01", "XX-001-XXX123", "Descripción 1", false, Categoria.OTROS);
        s.registrarMercaderia("COD05", "XX-003-XXX123", "Descripción 2", true, Categoria.DOCUMENTACION);
        s.registrarMercaderia("COD09", "XX-006-XXX123", "Descripción 3", false, Categoria.OTROS);
    }

    @Test
    void buscarMercaderiaOk() {
        // Buscamos la primera que ingresó (debería ser la raíz del árbol de ids)
        retorno = s.buscarMercaderiaPorId("COD01");

        // Verificamos el éxito de la operación
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // Al ser la raíz, la cantidad de nodos visitados tiene que ser exactamente 1
        assertEquals(1, retorno.getValorInteger());

        // Verificamos que devuelva el toString correcto de la mercadería real
        assertEquals("COD01;XX-001-XXX123;Descripción 1;false;Otros", retorno.getValorString());
    }

    @Test
    public void buscarTerceraMercaderiaPorIdOk() {
        // Buscamos la tercera mercadería
        retorno = s.buscarMercaderiaPorId("COD09");

        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // Visitó la raíz y los otros dos nodos, la cantidad de visitados es 3
        assertEquals(3, retorno.getValorInteger());

        // Verificamos que traiga sus datos específicos
        String esperado = "COD09;XX-006-XXX123;Descripción 3;false;Otros";
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    public void buscarMercaderiaPorIdVacioONull() {
        // Debe retornar ERROR_1 en ambos casos

        // Id vacío
        Retorno retornoVacio = s.buscarMercaderiaPorId("");
        assertEquals(Retorno.Resultado.ERROR_1, retornoVacio.getResultado());

        // Id null
        Retorno retornoNull= s.buscarMercaderiaPorId(null);
        assertEquals(Retorno.Resultado.ERROR_1, retornoNull.getResultado());
    }

    @Test
    public void buscarMercaderiaPorIdNoExiste() {
        // Buscamos un id que no está registrado
        Retorno retorno = s.buscarMercaderiaPorId("12345");

        // Debe retornar ERROR_2
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }
}
