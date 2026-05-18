package sistema;
import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Test07ListarMercaderiasPorCodigoAscendente {

        private Sistema s;

        @BeforeEach
        public void setUp() {

            s = new ImplementacionSistema();
            s.inicializarSistema(10);
        }

        @Test
        public void listarMercaderiasSistemaVacioOk() {

            Retorno resultado = s.listarMercaderiasPorCodigoAscendente();

            // Se espera que la operación sea exitosa ya que no hay errores posibles
            assertEquals(Retorno.Resultado.OK, resultado.getResultado());
            // El valorString debe ser un texto completamente vacío
            assertEquals("", resultado.getValorString());
        }

        @Test
        public void listarMercaderiasUnaSolaMercaderiaOk() {
            //Registramos una única mercadería con formato de código válido
            s.registrarMercaderia("12345", "MN-001-ABC123", "Pata de Chancho", false, Categoria.ALIMENTOS);

            Retorno resultado = s.listarMercaderiasPorCodigoAscendente();

            assertEquals(Retorno.Resultado.OK, resultado.getResultado());

            String esperado = "12345;MN-001-ABC123;Pata de Chancho;false;Alimentos";
            assertEquals(esperado, resultado.getValorString());
        }

        @Test
        public void listarMercaderiaMultiplesMercaderiasOrdenAscendenteOk() {
            // Registramos mercaderías ingresadas en desorden alfabético de código


            s.registrarMercaderia("1", "MN-001-ABC123", "Pata de Chancho", false, Categoria.ALIMENTOS);

            s.registrarMercaderia("2", "AB-111-ALFA99", "Documentación oficial", true, Categoria.DOCUMENTACION);

            s.registrarMercaderia("3", "ZA-999-OMEGA1", "Campera de abrigo", false, Categoria.TEXTIL);

            Retorno resultado = s.listarMercaderiasPorCodigoAscendente();

            assertEquals(Retorno.Resultado.OK, resultado.getResultado());

            // El resultado esperado DEBE estar ordenado por código ascendente (AB -> MN -> ZA)
            // Los elementos se separan por '|' y el último NO debe llevar el carácter pipe
            String esperado =   "2;AB-111-ALFA99;Documentación oficial;true;Documentación|" +
                                "1;MN-001-ABC123;Pata de Chancho;false;Alimentos|" +
                                "3;ZA-999-OMEGA1;Campera de abrigo;false;Textil";

            assertEquals(esperado, resultado.getValorString());
        }

        @Test
        public void listarMercaderiasVerificarNoPipeAlFinal() {
            //Verificación específica del límite del String para asegurar que el deleteCharAt funcionó
            s.registrarMercaderia("10", "AA-123-AAAAAA", "Item A", false, Categoria.OTROS);
            s.registrarMercaderia("20", "BB-123-BBBBBB", "Item B", true, Categoria.OTROS);

            Retorno resultado = s.listarMercaderiasPorCodigoAscendente();

            String stringFinal = resultado.getValorString();

            assertFalse(stringFinal.endsWith("|"), "Error: El listado final no debe terminar con el carácter pipe '|'.");
        }





}
