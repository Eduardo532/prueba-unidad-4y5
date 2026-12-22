package cl.ufro.isoft.parking;

public class AgreementDiscount {

    private static final int PURCHASE_THRESHOLD = 20000;
    private static final int PURCHASE_REBATE = 1000;

    public int apply(int fee, String agreement, int purchaseAmount) {
        if (fee < 0) {
            throw new IllegalArgumentException("Fee must not be negative");
        }
        if (purchaseAmount < 0) {
            throw new IllegalArgumentException("Purchase amount must not be negative");
        }

        int finalAmount = applyAgreement(fee, agreement);
        if (purchaseAmount >= PURCHASE_THRESHOLD) {
            finalAmount -= PURCHASE_REBATE;
        }
        return Math.max(0, finalAmount);
    }

    private int applyAgreement(int fee, String agreement) {
        if (agreement == null || agreement.isEmpty()) {
            return fee;
        }
        return switch (agreement) {
            case "STUDENT" -> (int) ((long) fee * 70 / 100);
            case "STAFF" -> (int) ((long) fee * 50 / 100);
            default -> throw new IllegalArgumentException("Unknown agreement: " + agreement);
        };
    }
}
