public class MemberCustomer extends Customer{

    @Override
    public int calculateDiscount(int amount) {
        return super.calculateDiscount(amount);
    }

    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return paymentAmount * 5 / 100;
    }
}
