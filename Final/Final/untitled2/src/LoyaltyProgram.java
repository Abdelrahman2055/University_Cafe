public class LoyaltyProgram {

    private static final int POINTS_PER_10_EGP = 1;


    public void awardPoints(Student student, double amount) {
        int points = (int) (amount / 10) * POINTS_PER_10_EGP;
        student.addPoints(points);
        System.out.println("✅ Awarded " + points + " loyalty points to " + student.getName());
    }


    public boolean redeemPoints(Student student, int points) {
        if (student.getLoyaltyPoints() >= points) {
            student.redeemPoints(points);
            System.out.println("🎁 " + student.getName() + " redeemed " + points + " points.");
            return true;
        } else {
            System.out.println("⚠️ Not enough points for redemption.");
            return false;
        }
    }
}
