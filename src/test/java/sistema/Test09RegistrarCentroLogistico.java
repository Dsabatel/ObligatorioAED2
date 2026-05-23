package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test09RegistrarCentroLogistico {

    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        s.inicializarSistema(4);
    }

    @Test
    public void registrarCentroLogisticoOk() {
        Retorno retorno = s.registrarCentroLogistico("CL01", "Centro Norte", "Montevideo", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());
    }

    @Test
    public void registrarCentroLogisticoYaHayMaxCentros() {
        s.registrarCentroLogistico("CL01", "Centro Norte", "Montevideo", "Av. Italia 1234");
        s.registrarCentroLogistico("CL02", "Centro Sur", "Canelones", "Ruta 1 km 20");
        s.registrarCentroLogistico("CL03", "Centro Este", "Maldonado", "Ruta 9 km 10");
        s.registrarCentroLogistico("CL04", "Centro Oeste", "Colonia", "Ruta 1 km 180");
        Retorno retorno = s.registrarCentroLogistico("CL05", "Centro Extra", "Rivera", "Ruta 5 km 500");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    public void registrarCentroLogisticoParametrosVaciosONull() {
        Retorno retorno = s.registrarCentroLogistico("", "Centro Norte", "Montevideo", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico(null, "Centro Norte", "Montevideo", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", "", "Montevideo", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", null, "Montevideo", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", "Centro Norte", "", "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", "Centro Norte", null, "Av. Italia 1234");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", "Centro Norte", "Montevideo", "");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());

        retorno = s.registrarCentroLogistico("CL01", "Centro Norte", "Montevideo", null);
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    public void registrarCentroLogisticoYaExisteCentroLogistico() {
        s.registrarCentroLogistico("CL01", "Centro Norte", "Montevideo", "Av. Italia 1234");
        Retorno retorno = s.registrarCentroLogistico("CL01", "Centro Sur", "Canelones", "Ruta 1 km 20");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }
}
