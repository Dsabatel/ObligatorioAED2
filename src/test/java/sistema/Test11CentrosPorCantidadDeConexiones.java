package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test11CentrosPorCantidadDeConexiones {
    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        s.inicializarSistema(10);

        s.registrarCentroLogistico("CL01", "Centro Central", "Montevideo", "Av. Italia");
        s.registrarCentroLogistico("CL02", "Centro Norte", "Canelones", "Ruta 5");
        s.registrarCentroLogistico("CL03", "Centro Sur", "Maldonado", "Ruta 9");
        s.registrarCentroLogistico("CL04", "Centro Este", "Rocha", "Ruta 15");
        s.registrarCentroLogistico("CL05", "Centro Oeste", "Colonia", "Ruta 1");
    }

    @Test
    public void testCentrosPorCantidadDeConexionesOkNivel1() {
        // Armamos conexiones directas desde CL01 (Nivel 1)
        s.registrarConexion("CL01", "CL02", 20, 15);
        s.registrarConexion("CL01", "CL03", 50, 40);

        // Conexión a un nivel más lejano (Nivel 2)
        s.registrarConexion("CL02", "CL04", 100, 90);

        // Al pedir cantidad = 1, solo debe alcanzar CL02 y CL03.
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL01", 1);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado = "CL01;Centro Central;Montevideo;Av. Italia|" +
                "CL02;Centro Norte;Canelones;Ruta 5|" +
                "CL03;Centro Sur;Maldonado;Ruta 9";
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesOkNivel2() {
        // CL01 -> CL02 (Nivel 1) -> CL04 (Nivel 2)
        s.registrarConexion("CL01", "CL02", 20, 15);
        s.registrarConexion("CL02", "CL04", 100, 90);

        // CL01 -> CL05 (Nivel 1)
        s.registrarConexion("CL01", "CL05", 120, 100);

        // Al pedir cantidad = 2, debe listar CL01, CL02, CL04 y CL05 ordenados por código.
        // CL01 (nivel 0)-> CL02 CL05 (nivel 1)-> CL04 (nivel 2)
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL01", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado = "CL01;Centro Central;Montevideo;Av. Italia|" +
                "CL02;Centro Norte;Canelones;Ruta 5|" +
                "CL04;Centro Este;Rocha;Ruta 15|" +
                "CL05;Centro Oeste;Colonia;Ruta 1";
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesOkNivelCero() {

        s.registrarConexion("CL01", "CL02", 20, 15);

        // Si la cantidad permitida es 0, no puede realizar ningún salto.
        // Se incluye solo el origen.
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL01", 0);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("CL01;Centro Central;Montevideo;Av. Italia", retorno.getValorString());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesOkSinSalidas() {
        // CL05 está registrado pero no tiene ninguna arista saliente hacia otros nodos.
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL05", 5);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
        assertEquals("CL05;Centro Oeste;Colonia;Ruta 1", retorno.getValorString());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesOkNoDuplicados() {
        s.registrarConexion("CL01", "CL02", 20, 15);
        s.registrarConexion("CL01", "CL03", 100, 90);
        s.registrarConexion("CL02", "CL04", 85, 60);
        s.registrarConexion("CL03", "CL04", 80, 55);

        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL01", 2);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        String esperado = "CL01;Centro Central;Montevideo;Av. Italia|" +
                "CL02;Centro Norte;Canelones;Ruta 5|" +
                "CL03;Centro Sur;Maldonado;Ruta 9|" +
                "CL04;Centro Este;Rocha;Ruta 15";
        assertEquals(esperado, retorno.getValorString());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesCantidadMenorQueCero() {
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL01", -1);
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesCodigoInvalido() {
        assertEquals(Retorno.Resultado.ERROR_2, s.redCentrosPorCantidadDeConexiones(null, 2).getResultado());
        assertEquals(Retorno.Resultado.ERROR_2, s.redCentrosPorCantidadDeConexiones("", 2).getResultado());
        assertEquals(Retorno.Resultado.ERROR_2, s.redCentrosPorCantidadDeConexiones("   ", 2).getResultado());
    }

    @Test
    public void testCentrosPorCantidadDeConexionesCentroNoRegistrado() {
        // "CL99" no existe en nuestra base de datos
        Retorno retorno = s.redCentrosPorCantidadDeConexiones("CL99", 2);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

}
