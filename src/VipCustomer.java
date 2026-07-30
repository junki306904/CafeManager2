public class VipCustomer extends Customer{

    @Override
    public int calculateDiscount(int orderAmount) {
        return orderAmount * 10 / 100;
    }

    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return paymentAmount * 10 / 100;
    }
}
