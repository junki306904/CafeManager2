public class Menu extends Product{

    private String category;

    Menu() {
    }
    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("카테고리 : " + category);
    }

    Menu(int number, String name, int price, int stock, String category ) {
        super(number, name, price, stock);
        this.category = category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
