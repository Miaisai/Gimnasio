package gimnasio;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class SocioTest {

    //El que he hecho sin mirar.
    @ParameterizedTest(name = "El numero de socio es [{0}], de nomre {1}, con la cuota{3}, se revisa el mensaje{4}")
    @CsvSource({
            "'', 'Keira', true, 'numero'",
            "'   ', 'Lucas', true, 'numero'"
    })
    void numeroNoValidoError(String numero, String nombre, boolean cuota, String fragmentoEsperado) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Socio(numero, nombre, cuota));
        assertTrue(ex.getMessage().contains(fragmentoEsperado));
    }

    //Practicas...
    @ParameterizedTest(name = "el numero [{0}] no vale")
    @ValueSource(strings = {"", "    "})
    void numeroNoValidoExepcion(String numero) {
        assertThrows(IllegalArgumentException.class, () -> new Socio(numero, "Claudia", true));
    }

    @Test
    void numeroNoValidoMensajeCorrecto() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Socio("", "Keira", true));
        assertEquals("Un socio necesita un numero", ex.getMessage());
    }

    @Test
    void conLosDatosMalAvisaDelNumero() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> new Socio("   ", "Keira", true));
        assertTrue(ex.getMessage().contains("numero"));
    }

    @ParameterizedTest(name = "El numero de socio [{0}] con nombre {1} con la cuota {3}")
    @CsvSource({"'  ', 'Keira', true, 'numero'", "'', 'Lucas', true, 'numero'"})
    void pruebaParametrized(String numero, String nombre, boolean cuota, String mensajeEsperado) {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> new Socio(numero, nombre, cuota));
        assertTrue(ex.getMessage().contains(mensajeEsperado),
                "El mensaje tenia que hablar del " + mensajeEsperado + ", y dice: " + ex.getMessage());
    }

}


