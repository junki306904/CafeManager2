import java.util.Scanner;
public class CafeManager {
    Scanner sc = new Scanner(System.in);
    private final int MAX_MENU = 10;
    private final int MAX_CUSTOMER = 10;
    private final int MAX_ORDER = 30;
    Menu[] menu = new Menu[MAX_MENU];
    Customer[] cs = new Customer[MAX_CUSTOMER];
    Order[] order = new Order[MAX_ORDER];
    int menuCount = 0;

    public void addMenu() {
        if(menuCount == MAX_MENU) {
            System.out.println("상품을 더 이상 등록할 수 없습니다");
            return;
        }
        System.out.print("메뉴 번호 : ");
        int number = sc.nextInt();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getNumber() == number) {
                System.out.println("이미 등록된 상품 번호입니다");
                return;
            }
        }
        System.out.print("메뉴 이름 : ");
        String name = sc.next();
        System.out.print("카테고리 : ");
        String category = sc.next();
        System.out.print("가격 : ");
        int price = sc.nextInt();
        System.out.print("재고 수량 : ");
        int stock = sc.nextInt();
        menu[menuCount++] = new Menu(number, name, price, stock, category);
        System.out.println("상품 등록이 완료되었습니다");
    }

    public void printAllMenuInfo() {
        if(menu[0] == null) {
            System.out.println("등록된 상품이 없습니다");
            return;
        }
        for(int i = 0; i < menuCount; i++) {
            menu[i].printInfo();
        }
    }
}
