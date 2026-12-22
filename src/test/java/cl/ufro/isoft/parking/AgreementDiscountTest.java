package cl.ufro.isoft.parking;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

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
}
