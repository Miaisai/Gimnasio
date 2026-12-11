package gimnasio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class ClaseDirigidaTest {
    private ClaseDirigida spinning;
    private ClaseDirigida yoga;
    private Socio lucia;
    private Socio marina;
    private Socio mario;
    private Socio juan;
    private Socio ruben;



    @BeforeEach
    void prepararElGimnasio() {
        spinning = new ClaseDirigida("Spinning", 2);
        yoga= new ClaseDirigida("yoga", 5);
        lucia = new Socio("S-001", "Lucía", true);
        marina = new Socio("S-002", "Marina", true);
        mario = new Socio("S-003", "Mario", true);
        juan = new Socio("S-004", "Juan", true);
        ruben= new Socio ("s-005", "Ruben", false);

    }



    @Test
    @DisplayName("Un socio con la cuota al día entra si hay plaza")
    void socioConCuotaAlDiaEntra() {
        boolean inscrito = spinning.inscribir(lucia);
        assertTrue(inscrito);
        assertEquals(1, spinning.plazasLibres());
    }


    @Test
    @DisplayName("Un socio no se puede incribir con aforo completo")
    void noSuperarAforo() {
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 2);
        spinning.inscribir(mario);
        spinning.inscribir(marina);

        boolean tercero = spinning.inscribir(juan);
        assertFalse(tercero);
        assertEquals(0, spinning.plazasLibres());
    }

    @Test
    @DisplayName("El mismo socio no puede incribirse dos veces")
    void noPoderinscribirsedosVeces() {

        yoga.inscribir(marina);

        assertFalse(yoga.inscribir(marina));
        assertEquals(4, yoga.plazasLibres());
    }

    @Test
    @DisplayName("No se pueden matricular sin la cuota al dia")
    void noIncribirSinCuotaAlDia() {
        assertFalse(yoga.inscribir(ruben));
    }

    @Test
    @DisplayName("Se elimina un usuario de la clase al darse de baja")
    void darDeBaja() {
        spinning.inscribir(juan);
        boolean cancela = spinning.cancelar(juan);
        assertTrue(cancela);
        assertEquals(5, yoga.plazasLibres());
    }


    @Test
    @DisplayName("Nombre de la clase")
    void nombreDeLaClase() {
        assertEquals("Spinning", spinning.getNombre());

        //Esta comprobación donde es realmente importante es el gestor de reservas

    }
    @Test
    @DisplayName("Cada prueba parte de una clase vacía")
    void cadaPruebaParteDeCero() {
        assertEquals(2, spinning.plazasLibres());
    }
    @ParameterizedTest(name = "un aforo de {0} no vale")
    @ValueSource(ints = {0, -1, -5})
    @DisplayName("No se puede crear una clase con aforo no positivo")
    void aforoNoValidoLanzaExcepcion(int aforo) {
        assertThrows(IllegalArgumentException.class,
                () -> new ClaseDirigida("Spinning", aforo));
    }
    @ParameterizedTest(name = "aforo {0} con {1} inscritos deja {2} plazas")
    @CsvSource({
            "3, 0, 3",
            "3, 1, 2",
            "3, 3, 0",
            "5, 2, 3",
            "1, 1, 0",
            "4, 3, 1",
            "8, 3, 5"
    })
    @DisplayName("Las plazas libres son el aforo menos los inscritos")
    void plazasLibresSegunInscritos(int aforo, int inscritos, int plazasEsperadas) {
        ClaseDirigida clase = new ClaseDirigida("Yoga", aforo);
        for (int i = 1; i <= inscritos; i++) {
            clase.inscribir(new Socio("S-" + i, "Socio " + i, true));
        }
        assertEquals(plazasEsperadas, clase.plazasLibres()); }

@ParameterizedTest(name="el nombre es [{0}] no vale")
    @ValueSource(strings = {"", "     "})
    void nombreNoValidoLanzaExcepcion(String nombre){
        assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida (nombre, 10));
}

@Test
@DisplayName("El mensaje del aforo dice que la regla se ha roto")
    void mensajeDeAforoNoValido(){
        IllegalArgumentException ex= assertThrows(
        IllegalArgumentException.class, () -> new ClaseDirigida("Spinnning", 0));
        assertEquals("El aforo debe ser mayor que cero", ex.getMessage());
}
    @Test
    void conLosDosDatosMalAvisaDelNombre() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new ClaseDirigida("", 0));
        assertTrue(ex.getMessage().contains("nombre"));
    }

    @ParameterizedTest(name= "nombre [{0}] y aforo {1}/> mensaje sobre el {2}")
    @CsvSource({
            "Spinning, 0, aforo",
            "Spinning, -3, aforo",
            "'', 5, nombre",
            "'   ',     5, nombre"
})
    void cadaDAtoNoValidoTieneSuMensaje(String nombre, int aforo, String fragmentoEsperado){
        IllegalArgumentException ex= assertThrows(IllegalArgumentException.class, () -> new ClaseDirigida(nombre, aforo));
        assertTrue(ex.getMessage().contains(fragmentoEsperado),
                "El mensaje tendría que hablar del " + fragmentoEsperado+ "y dice: "+ ex.getMessage());
    }
}






