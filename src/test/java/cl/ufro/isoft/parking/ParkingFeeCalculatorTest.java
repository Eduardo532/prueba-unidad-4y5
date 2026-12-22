package cl.ufro.isoft.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ParkingFeeCalculatorTest {

    private final ParkingFeeCalculator calculator = new ParkingFeeCalculator();

    @Test
    void debeLanazarExepcionSiMinutosSonNegativos(){
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(-1,"CAR",false));
    }
    @Test
    void debeLanzarExepcionSiSuperaMaximoDiario() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(1441, "CAR", false));
    }

    @Test
    void debeSerGratisHastaQuinceMinutos() {
        assertEquals(0, calculator.calculate(15, "CAR", false));
    }

    @Test
    void debeCobrarUnaHoraConQuinceminutos() {
        assertEquals(1200, calculator.calculate(16, "CAR", false));
    }

    @Test
    void debeCobrarDosHorasPorFraccionParaAuto() {
        assertEquals(2400, calculator.calculate(90, "CAR", false));
    }

    @Test
    void debeCobrarDosHorasPorFraccionParaMoto() {
        assertEquals(1200, calculator.calculate(61, "MOTORCYCLE", false));
    }

    @Test
    void debeCobrarDosHorasPorFraccionParaCamioneta() {
        assertEquals(3000, calculator.calculate(61, "PICKUP", false));
    }

    @Test
    void debeLanzarExcepcionSiTipoVehiculoNoExiste() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(30, "BUS", false));
    }

    @Test
    void debeLanzarExcepcionSiTipoVehiculoEsNulo() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculate(30, null, false));
    }

    @Test
    void debeAplicarTopeDiarioParaMoto() {
        assertEquals(4800, calculator.calculate(600, "MOTORCYCLE", false));
    }

    @Test
    void debeAplicarTopeDiarioParaCamioneta() {
        assertEquals(12000, calculator.calculate(600, "PICKUP", false));
    }

    @Test
    void debeAplicarRecargoFinDeSemanaDespuesDelTope() {
        assertEquals(11520, calculator.calculate(600, "CAR", true));
    }

}
