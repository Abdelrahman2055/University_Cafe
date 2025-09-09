public class Student {
    private String studentId;
    private String name;
    private String password;
    private int loyaltyPoints;

    public Student(String studentId, String name, String password) {
        this.studentId = studentId;
        this.name = name;
        this.password = password;
        this.loyaltyPoints = 0;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public void addPoints(int points) {
        this.loyaltyPoints += points;
    }

    public void redeemPoints(int points) {
        if (points <= this.loyaltyPoints) {
            this.loyaltyPoints -= points;
        } else {
            throw new IllegalArgumentException("Not enough points to redeem");
        }
    }
}
