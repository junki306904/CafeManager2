public class NormalCustomer extends Customer{

    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return super.calculateEarnPoint(paymentAmount);
    }

    @Override
    public int calculateDiscount(int amount) {
        return super.calculateDiscount(amount);
    }
}
