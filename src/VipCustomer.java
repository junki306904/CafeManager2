public class VipCustomer extends Customer{

    VipCustomer(int csNumber, String csName){
        super(csNumber, csName);
    }

    @Override
    public String getCsLevel() {
        return "VIP 고객";
    }

    @Override
    public int calculateDiscount(int orderAmount) {
        return orderAmount * 10 / 100;
    }

    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return paymentAmount * 10 / 100;
    }
}
