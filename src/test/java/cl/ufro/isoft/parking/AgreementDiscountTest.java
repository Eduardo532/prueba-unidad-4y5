package cl.ufro.isoft.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AgreementDiscountTest {

    private final AgreementDiscount discount = new AgreementDiscount();

    @Test
    void debeMantenerTarifaSiConvenioEsNulo() {
        assertEquals(2400, discount.apply(2400, null, 0));
    }

    @Test
    void debeMantenerTarifaSiConvenioEstaVacio() {
        assertEquals(2400, discount.apply(2400, "", 0));
    }

    @Test
    void debeAplicarTreintaPorCientoParaStudent() {
        assertEquals(1680, discount.apply(2400, "STUDENT", 0));
    }

    @Test
    void debeAplicarCincuentaPorCientoParaStaff() {
        assertEquals(600, discount.apply(1200, "STAFF", 0));
    }

    @Test
    void debeDescartarDecimalesDelMontoFinal() {
        assertEquals(10, discount.apply(15, "STUDENT", 0));
    }

    @Test
    void debeRebajarMilSiComprasSonVeinteMilSinConvenio() {
        assertEquals(1400, discount.apply(2400, null, 20000));
    }

    @Test
    void noDebeRebajarSiComprasSonMenoresAVeinteMil() {
        assertEquals(1680, discount.apply(2400, "STUDENT", 19999));
    }

    @Test
    void debeAplicarRebajaDespuesDelConvenioYNoSerMenorACero() {
        assertEquals(0, discount.apply(1200, "STAFF", 25000));
    }

    @Test
    void debeLanzarExcepcionSiTarifaEsNegativa() {
        assertThrows(IllegalArgumentException.class, () -> discount.apply(-1, "STUDENT", 0));
    }

    @Test
    void debeLanzarExcepcionSiComprasSonNegativas() {
        assertThrows(IllegalArgumentException.class, () -> discount.apply(2400, null, -1));
    }

    @Test
    void debeLanzarExcepcionSiConvenioEsDesconocido() {
        assertThrows(IllegalArgumentException.class, () -> discount.apply(2400, "VIP", 0));
    }

    @Test
    void debeLanzarExcepcionSiConvenioEsSoloEspacios() {
        assertThrows(IllegalArgumentException.class, () -> discount.apply(2400, "   ", 0));
    }
}
