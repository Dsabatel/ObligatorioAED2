package sistema;

import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test12ViajeCostoMinimoDistancia {

    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        // Inicializamos con espacio para 5 centros
        s.inicializarSistema(5);

        // Registramos los centros
        s.registrarCentroLogistico("CL01", "Centro Sur", "Montevideo", "Av. Italia 1234");
        s.registrarCentroLogistico("CL02", "Centro Este", "Canelones", "Ruta Interbalnearia km 22");
        s.registrarCentroLogistico("CL03", "Centro Playa", "Maldonado", "Ruta 10 km 100");
        s.registrarCentroLogistico("CL04", "Centro Oeste", "Colonia", "Ruta 1 km 170");

        // Registramos las conexiones (Origen, Destino, Distancia, Tiempo)
        s.registrarConexion("CL01", "CL02", 10, 50); // Ruta corta, lenta
        s.registrarConexion("CL02", "CL03", 15, 50); // Ruta corta, lenta
        s.registrarConexion("CL01", "CL03", 50, 10); // Ruta LARGA, muy rápida
    }

    @Test
    public void test12_ParametrosVaciosONull() {
        // ERROR 1: Si alguno de los parámetros es vacío o null
        Retorno retorno = s.viajeCostoMinimoDistancia(null, "CL03");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());

        retorno = s.viajeCostoMinimoDistancia("CL01", "");
        assertEquals(Retorno.Resultado.ERROR_1, retorno.getResultado());
    }

    @Test
    public void test12_OrigenInexistente() {
        // ERROR 2: Si no existe el centro logístico origen
        Retorno retorno = s.viajeCostoMinimoDistancia("CL99", "CL03");
        assertEquals(Retorno.Resultado.ERROR_2, retorno.getResultado());
    }

    @Test
    public void test12_DestinoInexistente() {
        // ERROR 3: Si no existe el centro logístico destino
        Retorno retorno = s.viajeCostoMinimoDistancia("CL01", "CL99");
        assertEquals(Retorno.Resultado.ERROR_3, retorno.getResultado());
    }

    @Test
    public void test12_SinCamino() {
        // ERROR 4: Si no hay camino entre el origen y el destino
        // Intentamos llegar a CL04 (Colonia) que no tiene aristas de entrada
        Retorno retorno = s.viajeCostoMinimoDistancia("CL01", "CL04");
        assertEquals(Retorno.Resultado.ERROR_4, retorno.getResultado());
    }

    @Test
    public void test12_CaminoDistanciaOk() {
        // Camino feliz: El más eficiente en distancia de CL01 a CL03
        Retorno retorno = s.viajeCostoMinimoDistancia("CL01", "CL03");

        // Verificamos que dio OK
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // Verificamos los kilómetros: 10 + 15 = 25
        assertEquals(25, retorno.getValorInteger());

        // Verificamos la ruta devuelta (CL01 -> CL02 -> CL03)
        // Usamos el formato esperado: id;nombre;departamento;direccion separados por |
        String caminoEsperado = "CL01;Centro Sur;Montevideo;Av. Italia 1234|" +
                "CL02;Centro Este;Canelones;Ruta Interbalnearia km 22|" +
                "CL03;Centro Playa;Maldonado;Ruta 10 km 100";

        assertEquals(caminoEsperado, retorno.getValorString());
    }
}