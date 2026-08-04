interface CustomerType {
    int NORMAL_CUSTOMER = 1;
    int MEMBER_CUSTOMER = 2;
    int VIP_CUSTOMER = 3;
}

public class Customer {

    private int csNumber;
    private String csName;
    private int point;
    private int totalPayAmount;

    Customer(int csNumber, String csName) {
        this.csNumber = csNumber;
        this.csName = csName;
    }

    public int getTotalPayAmount() {
        return totalPayAmount;
    }

    public void updateTotalPayment(int amount) {
        totalPayAmount += amount;
    }

    public int getPoint() {
        return point;
    }

    public String getCsName() {
        return csName;
    }

    public String getCsType() {
        return "";
    }

    public void setCsName(String csName) {
        this.csName = csName;
    }

    public int getCsNumber() {
        return csNumber;
    }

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

    public void printInfo() {
        System.out.println("==============================");
        System.out.println("고객 번호 : " + csNumber);
        System.out.println("고객 이름 : " + csName);
        System.out.println("고객 등급 : " + getCsType());
        System.out.println("보유 포인트 : " + point);
        System.out.println("누적 결제 금액 " + totalPayAmount);
    }
}
