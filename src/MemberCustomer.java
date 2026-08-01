public class MemberCustomer extends Customer{

    MemberCustomer(int csNumber, String csName){
        super(csNumber, csName);
    }

    @Override
    public String getCsLevel() {
        return "일반 회원";
    }


    @Override
    public int calculateDiscount(int amount) {
        return super.calculateDiscount(amount);
    }

    @Override
    public int calculateEarnPoint(int paymentAmount) {
        return paymentAmount * 5 / 100;
    }
}
