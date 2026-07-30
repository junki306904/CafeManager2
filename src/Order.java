public class Order {

    private int ordNumber;
    private int csNumber;
    private String csName;
    private int csLevel;
    private int menuNumber;
    private String menuName;
    private int orderAmount;
    private int totalBeforePayment;
    private int discountAmount;
    private int usedPointAmount;
    private int totalPayment;
    private int earnedPoint;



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
