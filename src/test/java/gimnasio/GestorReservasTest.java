package gimnasio;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GestorReservasTest {
    @Test
    @DisplayName("gestor de reservas")
    void reserva() {
        ClaseDirigida spinning = new ClaseDirigida("Spinning", 5);
        Socio Juan = new Socio("S-004", "Juan", true);

        boolean inscrito = spinning.inscribir(Juan);
        assertTrue(inscrito);
    }



}