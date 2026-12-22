package cl.ufro.isoft.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class PenaltyCalculatorTest {

    private final PenaltyCalculator calculator = new PenaltyCalculator();

    @Test
    void debeRetornarCeroSinExcesoDeMinutos() {
        assertEquals(0, calculator.calculate(0, false, false));
    }

    @Test
    void debeCobrarRecargoPorZonaReservada() {
        assertEquals(15000, calculator.calculate(30, false, true));
    }

    @Test
    void debeCobrarRecargoPorReincidencia() {
        assertEquals(9000, calculator.calculate(30, true, false));
    }

    @Test
    void debeCobrarSoloMultaBaseSinRecargos() {
        assertEquals(5000, calculator.calculate(30, false, false));
    }

    @Test
    void debeSumarBloqueAdicionalDentroDelCiclo() {
        assertEquals(8000, calculator.calculate(90, false, false));
    }

    @Test
    void debeDetenerCicloAlAlcanzarTopeDeVeinteMil() {
        assertEquals(20000, calculator.calculate(400, false, false));
    }
}
