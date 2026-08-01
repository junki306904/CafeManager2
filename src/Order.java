public class Order {

    private int ordNumber;
    private int csNumber;
    private String csName;
    private String csLevel;
    private int menuNumber;
    private String menuName;
    private int orderAmount;
    private int totalBeforePayment;
    private int discountAmount;
    private int usedPointAmount;
    private int totalPayment;
    private int earnedPoint;

    Order(int orderNumber, int csNumber, String csName, String csLevel, int menuNumber, String menuName, int orderAmount,
          int totalBeforePayment, int discountAmount, int usedPointAmount, int totalPayment, int earnedPoint) {
        this.orderAmount = orderNumber;
        this.csNumber = csNumber;
        this. csName = csName;
        this.csLevel = csLevel;
        this.menuNumber = menuNumber;
        this.menuName = menuName;
        this.orderAmount = orderAmount;
        this.totalBeforePayment = totalBeforePayment;
        this.discountAmount = discountAmount;
        this.usedPointAmount = usedPointAmount;
        this.totalPayment = totalPayment;
        this.earnedPoint = earnedPoint;
    }

    public String getMenuName() {
        return menuName;
    }

    public int getOrderAmount() {
        return orderAmount;
    }

    public int getCsNumber() {
        return csNumber;
    }

    public int getTotalBeforePayment() {
        return totalBeforePayment;
    }



    public void printOrderInfo() {
        System.out.println("주문 번호 : " + ordNumber);
        System.out.println("고객명 : " + csName);
        System.out.println("고객 등급 : " + csLevel);
        System.out.println("메뉴명 : " + menuName);
        System.out.println("주문 수량 : " + orderAmount);
        System.out.println("주문 전 금액 : " + totalBeforePayment);
        System.out.println("할인 금액 : " + discountAmount);
        System.out.println("사용 포인트 : " + usedPointAmount);
        System.out.println("최종 결제 금액 : " + totalPayment);
        System.out.println("적립 포인트 : " + earnedPoint);
    }
}
