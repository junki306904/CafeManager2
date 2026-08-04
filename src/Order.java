public class Order {

    private int ordNumber;
    private Customer c;
    private Menu m;
    private int orderAmount;
    private int totalBeforePayment;
    private int discountAmount;
    private int usedPointAmount;
    private int totalPayment;
    private int earnedPoint;

    Order(int orderNumber,Customer c,Menu m, int orderAmount,
          int totalBeforePayment, int discountAmount, int usedPointAmount, int totalPayment, int earnedPoint) {
        this.ordNumber = orderNumber;
        this.c = c;
        this.m = m;
        this.orderAmount = orderAmount;
        this.totalBeforePayment = totalBeforePayment;
        this.discountAmount = discountAmount;
        this.usedPointAmount = usedPointAmount;
        this.totalPayment = totalPayment;
        this.earnedPoint = earnedPoint;
    }

    public String getMenuName() {
        return m.getName();
    }

    public int getOrderAmount() {
        return orderAmount;
    }

    public int getCsNumber() {
        return c.getCsNumber();
    }

    public int getTotalBeforePayment() {
        return totalBeforePayment;
    }



    public void printOrderInfo() {
        System.out.println("주문 번호 : " + ordNumber);
        System.out.println("고객명 : " + c.getCsName());
        System.out.println("고객 등급 : " + c.getCsType());
        System.out.println("메뉴명 : " + m.getName());
        System.out.println("주문 수량 : " + orderAmount);
        System.out.println("주문 전 금액 : " + totalBeforePayment);
        System.out.println("할인 금액 : " + discountAmount);
        System.out.println("사용 포인트 : " + usedPointAmount);
        System.out.println("최종 결제 금액 : " + totalPayment);
        System.out.println("적립 포인트 : " + earnedPoint);
    }
}
