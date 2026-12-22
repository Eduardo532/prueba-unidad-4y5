package cl.ufro.isoft.parking;

public class AgreementDiscount {

    public int apply(int fee, String agreement, int purchaseAmount) {
        if (agreement == null || agreement.isEmpty()) {
            return fee;
        }
        if ("STUDENT".equals(agreement)) {
            return (int) ((long) fee * 70 / 100);
        }
        if ("STAFF".equals(agreement)) {
            return (int) ((long) fee * 50 / 100);
        }
        return -1;
    }
}
