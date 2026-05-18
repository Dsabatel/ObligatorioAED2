package sistema;
import interfaz.Categoria;
import interfaz.Retorno;
import interfaz.Sistema;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Test08ListarMercaderiasPorCategoria {

    private Sistema s;

    @BeforeEach
    public void setUp() {
        s = new ImplementacionSistema();
        // Inicializamos con un tamaño de ejemplo para la estructura
        s.inicializarSistema(10);
    }

    @Test
    public void listarPorCategoriaCategoriaVaciaOk() {
        // Escenario 1: La categoría existe pero no tiene ninguna mercadería registrada
        // Registramos una en otra categoría para asegurar que no altera el resultado
        s.registrarMercaderia("10", "AA-111-AAAAAA", "Televisor", false, Categoria.ELECTRONICA);

        Retorno resultado = s.listarMercaderiasPorCategoria(Categoria.TEXTIL);

        assertEquals(Retorno.Resultado.OK, resultado.getResultado());
        // Debe retornar un string completamente vacío
        assertEquals("", resultado.getValorString());
    }

    @Test
    public void listarPorCategoriaUnicoElementoOk() {
        // Hay un solo elemento en la categoría consultada
        s.registrarMercaderia("45", "TX-123-ABC999", "Remera básica", false, Categoria.TEXTIL);

        Retorno resultado = s.listarMercaderiasPorCategoria(Categoria.TEXTIL);

        assertEquals(Retorno.Resultado.OK, resultado.getResultado());
        // Formateado sin separador al final
        String esperado = "45;TX-123-ABC999;Remera básica;false;Textil";
        assertEquals(esperado, resultado.getValorString());
    }

    @Test
    public void listarPorCategoriaMultiplesOrdenadosPorIdOk() {
        // Registramos mercaderías de la misma categoría ingresadas en desorden de ID
        // El árbol de categorías debe ordenarlas ascendentemente por su ID (10 -> 20 -> 30)
        s.registrarMercaderia("20", "TX-222-BBBBBB", "Pantalón Jean", false, Categoria.TEXTIL);
        s.registrarMercaderia("10", "TX-111-AAAAAA", "Camisa Blanca", true, Categoria.TEXTIL);
        s.registrarMercaderia("30", "TX-333-CCCCCC", "Campera Abrigo", false, Categoria.TEXTIL);

        Retorno resultado = s.listarMercaderiasPorCategoria(Categoria.TEXTIL);

        assertEquals(Retorno.Resultado.OK, resultado.getResultado());

        // Validamos el orden estricto de IDs y la correcta separación por pipes sin remanente al final
        String esperado =   "10;TX-111-AAAAAA;Camisa Blanca;true;Textil|" +
                            "20;TX-222-BBBBBB;Pantalón Jean;false;Textil|" +
                            "30;TX-333-CCCCCC;Campera Abrigo;false;Textil";

        assertEquals(esperado, resultado.getValorString());
    }

    @Test
    public void listarPorCategoriaFiltradoEstrictoDeCategoriasOk() {
        // Verificamos que el método extraiga ÚNICAMENTE los elementos correspondientes
        // e ignore por completo las mercaderías de otros árboles del array

        s.registrarMercaderia("30", "EL-333-CCCCCC", "Licuadora", true, Categoria.ELECTRONICA);
        s.registrarMercaderia("20", "TX-222-BBBBBB", "Medias Algodón", false, Categoria.TEXTIL);
        s.registrarMercaderia("10", "EL-111-AAAAAA", "Microondas", false, Categoria.ELECTRONICA);

        // Consultamos explícitamente por ELECTRÓNICA
        Retorno resultado = s.listarMercaderiasPorCategoria(Categoria.ELECTRONICA);

        assertEquals(Retorno.Resultado.OK, resultado.getResultado());

        // El String debe contener solo los electrodomésticos ordenados por ID (10 -> 30)
        String esperado =   "10;EL-111-AAAAAA;Microondas;false;Electrónica|" +
                            "30;EL-333-CCCCCC;Licuadora;true;Electrónica";

        assertEquals(esperado, resultado.getValorString());

        // Salvaguarda: comprobar que la mercadería de TEXTIL no se coló en el listado
        assertFalse(resultado.getValorString().contains("Medias Algodón"),
                "Error: El listado filtrado contiene elementos pertenecientes a otra categoría.");
    }


}
