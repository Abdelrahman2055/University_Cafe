public class PaymentHandler {

    public enum PaymentType {
        CASH,
        CARD,
        LOYALTY
    }

    private PaymentType paymentType;
    private Student student;
    private String cardNumber;
    private String cardHolderName;



    public PaymentHandler(PaymentType paymentType) {
        this.paymentType = paymentType;
    }


    public PaymentHandler(String cardNumber, String cardHolderName, String expiryDate) {
        this.paymentType = PaymentType.CARD;
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;

    }


    public PaymentHandler(Student student) {
        this.paymentType = PaymentType.LOYALTY;
        this.student = student;
    }

    public boolean processPayment(double amount) {
        switch (paymentType) {
            case CASH:
                System.out.println("💵 Payment of " + amount + " EGP received in cash.");
                return true;

            case CARD:
                System.out.println("💳 Processing card payment for " + cardHolderName
                        + " [****" + cardNumber.substring(cardNumber.length() - 4) + "]"
                        + " of amount " + amount + " EGP");
                return true;

            case LOYALTY:
                int requiredPoints = (int) amount;
                if (student.getLoyaltyPoints() >= requiredPoints) {
                    student.redeemPoints(requiredPoints);
                    System.out.println("🎁 " + student.getName() + " paid " + amount + " EGP using loyalty points.");
                    return true;
                } else {
                    System.out.println("⚠️ Not enough loyalty points for " + student.getName());
                    return false;
                }

            default:
                throw new IllegalArgumentException("Unknown payment type");
        }
    }
}
