package cl.ufro.isoft.parking;

public class AgreementDiscount {

    public int apply(int fee, String agreement, int purchaseAmount) {
        if (agreement == null || agreement.isEmpty()) {
            return fee;
        }
        return -1;
    }
}
