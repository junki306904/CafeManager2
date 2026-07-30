public class Customer {

    private int csNumber;
    private String csName;
    private int point;
    private int totalPayAmount;
    private int csLevel;

    public int calculateDiscount(int orderAmount) {
        return 0;
    }

    public int calculateEarnPoint(int paymentAmount) {
        return 0;
    }

    public void addPoint(int amount) {
        point += amount;
    }

    public boolean usePoint(int amount) {
        if(point < 0 || amount > point) {
            return false;
        }
        point -= amount;
        return true;
    }
}
