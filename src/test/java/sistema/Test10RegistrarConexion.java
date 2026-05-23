package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test10RegistrarConexion {
    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        s.inicializarSistema(10);

        s.registrarCentroLogistico("CL01", "Centro A", "Montevideo", "Av. Italia 1234");
        s.registrarCentroLogistico("CL02", "Centro B", "Canelones", "Ruta 5 Km 20");
    }

    @Test
    public void registrarConexionOk() {
        Retorno retorno = s.registrarConexion("CL01", "CL02", 45, 30);
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    public void registrarConexionParametrosVaciosONulos() {
        // Origen null o vacío
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion(null, "CL02", 10, 10).getResultado());
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion("", "CL02", 10, 10).getResultado());
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion("   ", "CL02", 10, 10).getResultado());

        // Destino null o vacío
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion("CL01", null, 10, 10).getResultado());
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion("CL01", "", 10, 10).getResultado());
        assertEquals(Retorno.Resultado.ERROR_1, s.registrarConexion("CL01", "   ", 10, 10).getResultado());
    }

    @Test
    public void registrarConexionNoExisteOrigen() {
        // "CL99" no existe en el sistema
        Retorno retorno = s.registrarConexion("CL99", "CL02", 15, 20);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    public void registrarConexionNoExisteDestino() {
        // "CL99" no existe en el sistema
        Retorno retorno = s.registrarConexion("CL01", "CL99", 15, 20);
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    public void registrarConexionDistanciaInvalida() {
        // Distancia cero
        Retorno retornoCero = s.registrarConexion("CL01", "CL02", 0, 30);
        assertEquals(Retorno.Resultado.ERROR_4, retornoCero.getResultado());

        // Distancia negativa
        Retorno retornoNegativo = s.registrarConexion("CL01", "CL02", -5, 30);
        assertEquals(Retorno.Resultado.ERROR_4, retornoNegativo.getResultado());
    }

    @Test
    public void registrarConexionTiempoInvalido() {
        // Tiempo cero
        Retorno retornoCero = s.registrarConexion("CL01", "CL02", 50, 0);
        assertEquals(Retorno.Resultado.ERROR_5, retornoCero.getResultado());

        // Tiempo negativo
        Retorno retornoNegativo = s.registrarConexion("CL01", "CL02", 50, -10);
        assertEquals(Retorno.Resultado.ERROR_5, retornoNegativo.getResultado());
    }

    @Test
    public void registrarConexionYaExisteConexion() {
        // Primera inserción: OK
        Retorno primerRegistro = s.registrarConexion("CL01", "CL02", 45, 30);
        assertEquals(Retorno.Resultado.OK, primerRegistro.getResultado());

        // Intento de duplicar la misma conexión: ERROR_6
        Retorno segundoRegistro = s.registrarConexion("CL01", "CL02", 20, 15);
        assertEquals(Retorno.Resultado.ERROR_6, segundoRegistro.getResultado());
    }
}
