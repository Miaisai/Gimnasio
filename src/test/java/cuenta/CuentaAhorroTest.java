package cuenta;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {

    private CuentaAhorro cuenta;

    @BeforeEach
    void crearCuenta() {
        cuenta = new CuentaAhorro("Lucía", 100);
    }

    @Test
    void alIngresarElSaldoAumenta() {
        cuenta.ingresar(50);
        assertEquals(150, cuenta.getSaldo());
    }
    @Test
    void Nopuedocrearunacuentaconsaldonegativo(){
        assertThrows(IllegalArgumentException.class,() -> new CuentaAhorro("Noelia", -100));
    }
@Test
void podercrearunacuebtaconcero(){
        CuentaAhorro miCuenta = new CuentaAhorro("Noelia", 0);
        assertEquals(0,miCuenta.getSaldo());
}
    @Test
    @DisplayName("Ingresar un importe no válido lanza una excepción")
    void ingresarImporteNoValidoLanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> cuenta.ingresar(0));
    }

    @Test
    @DisplayName("Retirar mas dinero del que hay en la cuenta")
    void retirardemas() {
    assertFalse(cuenta.retirar(300));
}
    @Test
    @DisplayName("Retirar una importe negativo lanza una excepcion")
    void retirarunimportenegativo(){
        assertThrows(IllegalArgumentException.class, () -> cuenta.retirar(-100));
    }
    @Test
    @DisplayName("Se retira el dinero de la cuenta al retirar")
    void retirardirero(){
        boolean retirado = cuenta.retirar(30);

        assertTrue(retirado);
        assertEquals(70, cuenta.getSaldo());
    }
@Test
    void cuentaToString(){
    CuentaAhorro miCuenta = new CuentaAhorro("Noelia", 100.25);
    assertEquals("Noelia: 100.25 euros",miCuenta.toString());
}
@Test
    void Getnonmbretitular(){
    CuentaAhorro miCuenta = new CuentaAhorro("Noelia", 100.25);
    assertEquals("Noelia",miCuenta.getTitular());
}
}
