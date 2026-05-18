package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Test06BuscarMercaderiaPorCodigo {

    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        s.inicializarSistema(10);

        // Registramos tres mercaderías con códigos válidos
        s.registrarMercaderia("01", "AA-001-AAAAAA", "Alfajores", false, Categoria.ALIMENTOS);
        s.registrarMercaderia("02", "BB-002-BBBBBB", "Televisor", true, Categoria.ELECTRONICA);
        s.registrarMercaderia("03", "CC-003-CCCCCC", "Mesa de Trabajo", false, Categoria.OTROS);
    }

    @Test
    public void buscarMercaderiaPorCodigoOk() {
        // Buscamos la primera que ingresó (debería ser la raíz del árbol de códigos)
        Retorno retorno = s.buscarMercaderiaPorCodigo("AA-001-AAAAAA");

        // Verificamos el éxito de la operación
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // Al ser la raíz, la cantidad de nodos visitados tiene que ser exactamente 1
        assertEquals(1, retorno.getValorInteger());

        // Verificamos que devuelva el toString correcto de la mercadería real
        String esperado = "01;AA-001-AAAAAA;Alfajores;false;Alimentos";
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    public void buscarTerceraMercaderiaPorCodigoOk() {
        // Buscamos la tercera mercadería
        Retorno retorno = s.buscarMercaderiaPorCodigo("CC-003-CCCCCC");

        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // Visitó la raíz y los otros dos nodos, la cantidad de visitados es 3
        assertEquals(3, retorno.getValorInteger());

        // Verificamos que traiga sus datos específicos
        String esperado = "03;CC-003-CCCCCC;Mesa de Trabajo;false;Otros";
        assertEquals(esperado, retorno.getValorString());
    }


    @Test
    public void buscarMercaderiaPorCodigoNoExiste() {
        // Buscamos un código que cumple el formato pero no está registrado
        Retorno retorno = s.buscarMercaderiaPorCodigo("ZZ-999-ZZZZZZ");

        // Debe retornar ERROR_2
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }


    @Test
    public void buscarMercaderiaPorCodigoVacioOrNull() {
        // Debe retornar ERROR_1 en ambos casos

        // Código vacio
        Retorno retornoVacio = s.buscarMercaderiaPorCodigo("");
        assertEquals(Retorno.Resultado.ERROR_1, retornoVacio.getResultado());

        //Código null
        Retorno retornoNull= s.buscarMercaderiaPorCodigo(null);
        assertEquals(Retorno.Resultado.ERROR_1, retornoNull.getResultado());

    }
}