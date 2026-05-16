package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class Test04ListarMercaderiasPorIdAscendente {

    private Sistema s;

    @BeforeEach
    public void setUp() {
        // 1. Inicializamos el sistema de cero
        s = new ImplementacionSistema();
        s.inicializarSistema(10);

        // 2. Registramos mercaderías DESORDENADAS por ID
        // Insertamos primero el ID "03", luego el "01" y al final el "02"
        s.registrarMercaderia("03", "CC-003-CCCCCC", "Televisor", true, Categoria.ELECTRONICA);
        s.registrarMercaderia("01", "AA-001-AAAAAA", "Alfajores", false, Categoria.ALIMENTOS);
        s.registrarMercaderia("02", "BB-002-BBBBBB", "Sobre A", false, Categoria.DOCUMENTACION);
    }

    @Test
    public void listarMercaderiasPorIdAscendenteOk() {
        // 3. Ejecutamos la funcionalidad
        Retorno retorno = s.listarMercaderiasPorIdAscendente();

        // 4. Verificamos que devuelva OK
        assertEquals(Retorno.Resultado.OK, retorno.getResultado());

        // 5. Construimos la cadena que ESPERAMOS que devuelva (ordenada por ID: 01 -> 02 -> 03)
        // Formato "id;codigo;descripcion;fragil;categoria"
        String esperado = "01;AA-001-AAAAAA;Alfajores;false;Alimentos|" +
                "02;BB-002-BBBBBB;Sobre A;false;Documentación|" +
                "03;CC-003-CCCCCC;Televisor;true;Electrónica";

        // 6. Comparamos el String esperado con el valorString que generó el código
        assertEquals(esperado, retorno.getValorString());
    }


}
