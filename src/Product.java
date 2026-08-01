public class Product {

    private int number;
    private String name;
    private int price;
    private int stock;
    private boolean soldOut;

    Product() {}

    public int getNumber() {
        return number;
    }

    public boolean getSoldOut() {
        return soldOut;
    }

    public int getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    Product(int number, String name, int price, int stock) {
        this.number = number;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public void updateSoldOut() {
        if(stock == 0) {
             soldOut = true;
        }
    }

    public void addStock(int amount) {
        this.stock += amount;
        updateSoldOut();
    }

    public boolean reduceStock(int amount) {
        if(amount <= 0 || amount > stock) {
            return false;
        }
        stock -= amount;
        updateSoldOut();
        return true;
    }

    public void printInfo() {
        System.out.println("=========================");
        System.out.println("상품 번호 : " + number);
        System.out.println("상품 이름 : " + name);
        System.out.println("상품 가격 : " + price);
        System.out.println("재고 수량 : " + stock);
        if(soldOut == true) {
            System.out.println("품절 여부 : O");
        }
        else {
            System.out.println("품절 여부 : X");
        }
    }
}
