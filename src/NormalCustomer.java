public class NormalCustomer extends Customer{

    NormalCustomer(int csNumber, String csName){
        super(csNumber, csName);
    }

    @Override
    public String getCsLevel() {
        return "일반 고객";
    }


    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return super.calculateEarnPoint(paymentAmount);
    }

    @Override
    public int calculateDiscount(int amount) {
        return super.calculateDiscount(amount);
    }
}
