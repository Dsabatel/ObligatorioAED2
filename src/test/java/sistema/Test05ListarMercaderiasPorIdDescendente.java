package sistema;

import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

    public class Test05ListarMercaderiasPorIdDescendente {

        private Sistema s;

        @BeforeEach
        public void setUp() {
            // 1. Inicializamos el sistema de cero
            s = new ImplementacionSistema();
            s.inicializarSistema(10);

            // 2. Registramos mercaderías DESORDENADAS por ID
            s.registrarMercaderia("02", "BB-002-BBBBBB", "Sobre A", false, Categoria.DOCUMENTACION);
            s.registrarMercaderia("01", "AA-001-AAAAAA", "Alfajores", false, Categoria.ALIMENTOS);
            s.registrarMercaderia("03", "CC-003-CCCCCC", "Televisor", true, Categoria.ELECTRONICA);


        }

        @Test
        public void listarMercaderiasPorIdDescendenteOk() {
            // 3. Ejecutamos la funcionalidad
            Retorno retorno = s.listarMercaderiasPorIdDescendente();

            // 4. Verificamos que devuelva OK
            assertEquals(Retorno.Resultado.OK, retorno.getResultado());

            // 5. Construimos la cadena que ESPERAMOS que devuelva (ordenada por ID desc: 03 -> 02 -> 01)
            String esperado =
                            "03;CC-003-CCCCCC;Televisor;true;Electrónica|" +
                            "02;BB-002-BBBBBB;Sobre A;false;Documentación|" +
                            "01;AA-001-AAAAAA;Alfajores;false;Alimentos";


            // 6. Comparamos el String esperado con el valorString que generó el código
            assertEquals(esperado, retorno.getValorString());
        }



    }
