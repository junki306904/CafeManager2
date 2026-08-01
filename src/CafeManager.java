public class CafeManager {

    private final int MAX_MENU = 10;
    private final int MAX_CUSTOMER = 10;
    private final int MAX_ORDER = 30;
    private Menu[] menu = new Menu[MAX_MENU];
    private Customer[] cs = new Customer[MAX_CUSTOMER];
    private Order[] order = new Order[MAX_ORDER];
    private int menuCount = 0;
    private int customerCount = 0;
    private int orderCount = 0;
    private int orderNumberCount = 0;

    public void addMenu(InputMenu m) {
        if(menuCount == MAX_MENU) {
            System.out.println("더 이상 메뉴를 등록할 수 없습니다");
            return;
        }
        int number = m.inputMenuNumber();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getNumber() == number) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        Menu newMenu = m.getMenuInfo(number);
        menu[menuCount++] = newMenu;
        System.out.println("메뉴 등록이 완료되었습니다");
    }

    public void printAllMenuInfo() {
        if(menuCount == 0) {
            System.out.println("등록된 상품이 없습니다");
            return;
        }
        for(int i = 0; i < menuCount; i++) {
            menu[i].printInfo();
        }
    }

    public void findMenuByName(InputMenu m) {
        int count = 0;
        String name = m.inputMenuName();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getName().equals(name)) {
                menu[i].printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("해당 메뉴를 찾을 수 없습니다");
        }
    }

    public void editMenuInfo(InputMenu m) {
        int number = m.inputMenuNumber();
        int editMenu = m.inputEditMenuInfo();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getNumber() == number) {
                switch(editMenu) {
                    case 1:
                        String name = m.inputMenuName();
                        menu[i].setName(name);
                        break;
                    case 2:
                        String category = m.inputCategory();
                        menu[i].setCategory(category);
                        break;
                    case 3:
                        int price = m.inputPrice();
                        menu[i].setPrice(price);
                        break;
                    case 4:
                        int stock = m.inputStock();
                        menu[i].setStock(stock);
                        break;
                }
                menu[i].updateSoldOut();
                System.out.println("메뉴정보 수정이 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void deleteMenu(InputMenu m) {
        int number = m.inputMenuNumber();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getNumber() == number) {
                for(int j = i; j < menuCount-1; j++) {
                    menu[j] = menu[j+1];
                }
                menu[MAX_MENU - 1] = null;
                menuCount--;
                System.out.println("메뉴 삭제가 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void addStock(InputMenu m) {
        int number = m.inputMenuNumber();
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getNumber() == number) {
                menu[i].addStock(m.inputStock());
                menu[i].updateSoldOut();
                System.out.println("재고 추가가 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void soldOutMenu() {
        if(menuCount == 0) {
            System.out.println("품절 메뉴가 없습니다");
        }
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getSoldOut() == true) {
                menu[i].printInfo();
            }
        }
    }

    public void addCustomer(InputMenu m) {
        int csType = m.inputCustomerType();
        if (customerCount == MAX_CUSTOMER) {
            System.out.println("더 이상 고객을 등록할 수 없습니다");
            return;
        }
        int csNumber = m.inputCustomerNumber();
        for (int i = 0; i < customerCount; i++) {
            if (cs[i].getCsNumber() == csNumber) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        String csName = m.inputCustomerName();
        if (csType == 1) {
            cs[customerCount++] = new NormalCustomer(csNumber, csName);
        } else if (csType == 2) {
            cs[customerCount++] = new MemberCustomer(csNumber, csName);
        } else if (csType == 3) {
            cs[customerCount++] = new VipCustomer(csNumber, csName);
        }
        System.out.println("고객 등록이 완료되었습니다");
    }

    public void printAllCustomerInfo() {
        if(customerCount == 0) {
            System.out.println("등록된 고객이 없습니다");
            return;
        }
        for(int i = 0; i < customerCount; i++) {
            cs[i].printInfo();
        }
    }

    public void findCustomerByNumber(InputMenu m) {
        int number = m.inputCustomerNumber();
        for(int i = 0; i < customerCount; i++) {
            if(cs[i].getCsNumber() == number) {
                cs[i].printInfo();
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void editCustomerInfo(InputMenu m) {
        int number = m.inputCustomerNumber();
        for(int i = 0; i < customerCount; i++) {
            if(cs[i].getCsNumber() == number) {
                cs[i].setCsName(m.inputCustomerName());
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void getOrder(InputMenu m) {
        int totalBeforePayment;
        if (orderCount == MAX_ORDER) {
            System.out.println("더 이상 주문할 수 없습니다");
        }
        int csNumber = m.inputCustomerNumber();
        for (int i = 0; i < customerCount; i++) {
            if (cs[i].getCsNumber() == csNumber) {
                int menuNumber = m.inputMenuNumber();
                for (int j = 0; j < menuCount; j++) {
                    if (menu[j].getNumber() == menuNumber) {
                        if (menu[j].getSoldOut() == true) {
                            System.out.println("해당 메뉴는 품절되었습니다");
                            return;
                        }
                        int amount = m.inputOrderAmount();
                        totalBeforePayment = menu[j].getPrice() * amount;
                        if (amount > menu[j].getStock()) {
                            System.out.println("재고가 부족합니다");
                            return;
                        } else if (amount <= 0) {
                            System.out.println("주문 수량은 1개 이상이어야 합니다");
                            return;
                        } else {
                            System.out.println("주문 전 금액 : " + totalBeforePayment);
                                int point = m.inputPoint();
                                if(point > cs[i].getPoint()) {
                                    System.out.println("보유 포인트가 부족합니다");
                                    return;
                                }
                                int total = totalBeforePayment - cs[i].calculateDiscount(totalBeforePayment)
                                        - point;
                                menu[j].reduceStock(amount);
                                cs[i].addPoint(cs[i].calculateEarnPoint(totalBeforePayment));
                                cs[i].updateTotalPayment(total);
                                Order newOrder = new Order(orderNumberCount++, cs[i].getCsNumber(), cs[i].getCsName(), cs[i].getCsLevel(), menu[j].getNumber(),
                                        menu[j].getName(), amount, totalBeforePayment, cs[i].calculateDiscount(totalBeforePayment),
                                        point, total, cs[i].calculateEarnPoint(totalBeforePayment));
                                order[orderCount++] = newOrder;
                                System.out.println("주문이 완료되었습니다");
                                System.out.println("메뉴 명 : " + menu[j].getName());
                                System.out.println("주문 수량 : " + amount);
                                System.out.println("할인 금액 : " + cs[i].calculateDiscount(totalBeforePayment));
                                System.out.println("사용 포인트 : " + point);
                                System.out.println("최종 결제 금액 : " + total);
                                System.out.println("적립 포인트 : " + cs[i].calculateEarnPoint(totalBeforePayment));
                                System.out.println(orderCount);
                                return;
                        }
                    }
                }
                System.out.println("해당 메뉴를 찾을 수 없습니다");
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void printAllOrderInfo() {
        if(orderCount == 0) {
            System.out.println("등록된 주문이 없습니다");
        }
        for(int i = 0; i < orderCount; i++) {
            order[i].printOrderInfo();
        }
    }

    public void findOrderByCsNumber(InputMenu m) {
        int number = m.inputCustomerNumber();
        for(int i = 0; i < orderCount; i++) {
            if(order[i].getCsNumber() == number) {
                order[i].printOrderInfo();
            }
        }
        System.out.println("주문 내역을 찾을 수 없습니다");
    }

    public void totalSales() {
        int total = 0;
        for(int i = 0; i < orderCount; i++) {
            total += order[i].getTotalBeforePayment();
        }
        System.out.println("총 매출 : " + total);
    }

    public void salesByMenu() {
        if(orderCount == 0) {
            System.out.println("주문내역이 없습니다");
            return;
        }
        String[] m = new String[menuCount];
        int[] amount = new int[menuCount];
        int[] sales = new int[menuCount];
        for(int i = 0; i <orderCount; i++) {
            for(int j = 0; j < menuCount; j++) {
                if(order[i].getMenuName().equals(menu[j].getName()));
                m[j] = menu[j].getName();
            }
        }
        for(int i = 0; i < orderCount; i++) {
            for(int j = 0; j < m.length; j++) {
                if(order[i].getMenuName().equals(m[j])) {
                    amount[j] += order[i].getOrderAmount();
                }
            }
        }
        for(int i = 0; i < orderCount; i++) {
            for(int j = 0; j < m.length; j++) {
                if(order[i].getMenuName().equals(m[j])) {
                    sales[j] += order[i].getTotalBeforePayment();
                }
            }
        }
        for(int i = 0; i < m.length; i++) {
            System.out.println(m[i] + "- 판매 수량 : " + amount[i] + "개, 매출 : " + sales[i] + "원");
        }
    }

    public void payAmountByCustomer() {
        if(customerCount == 0) {
            System.out.println("등록된 고객이 없습니다");
        }
        for(int i = 0; i < customerCount; i++) {
            System.out.println(cs[i].getCsName() + " - 누적 결제 금액 : " + cs[i].getTotalPayAmount());
        }
    }

    public void customerPoint(InputMenu m) {
        int number = m.inputCustomerNumber();
        for(int i = 0; i < customerCount; i++) {
            if(cs[i].getCsNumber() == number) {
                System.out.println(cs[i].getCsName() + "님의 보유 포인트 : " + cs[i].getPoint());
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void findCustomerByLevel(InputMenu m) {
        int count = 0;
        String type = m.inputCustomerLevel();
        for(int i = 0; i < customerCount; i++) {
            if(cs[i].getCsLevel().equals(type)) {
                cs[i].printInfo();
            }
        }
        if(count == 0) {
            System.out.println("해당 등급의 고객을 찾을 수 없습니다");
        }
    }

    public void bestMenu() {
        if(orderCount == 0) {
            System.out.println("주문내역이 없습니다");
        }
        int best = 0;
        for(int i = 0; i < orderCount; i++) {
            if(order[i].getOrderAmount() > best) {
                best = order[i].getOrderAmount();
            }
        }
        for(int i = 0; i < orderCount; i++) {
            if(order[i].getOrderAmount() == best) {
                System.out.println(order[i].getMenuName());
            }
        }
    }

    public void sortByPrice() {
        if(menuCount == 0) {
            System.out.println("등록된 메뉴가 없습니다");
        }
        Menu[] copy = new Menu[MAX_MENU];
        for(int i = 0; i < menuCount; i++) {
            copy[i] = menu[i];
        }
        for(int i = 0; i < menuCount-1; i++) {
            for(int j = i+1; j < menuCount; j++) {
                if(copy[i].getPrice() > copy[j].getPrice()) {
                    Menu tmp = copy[i];
                    copy[i] = copy[j];
                    copy[j] = tmp;
                }
            }
        }
        for(int i = 0; i < menuCount; i++) {
            System.out.println(menu[i].getName());
        }
    }

    public void lowStockMenu() {
        int count = 0;
        for(int i = 0; i < menuCount; i++) {
            if(menu[i].getStock() <= 5 || menu[i].getSoldOut() == true) {
                System.out.println(menu[i].getName());
            }
        }
        if(count == 0) {
            System.out.println("재고 부족 메뉴가 없습니다");
        }
    }

    public void salesByLevel() {
        int[] sales = new int[3];
        for(int i = 0; i < customerCount; i++) {
            if(cs[i].getCsLevel().equals("일반 고객")) {
                sales[0] += cs[i].getTotalPayAmount();
            }else if (cs[i].getCsLevel().equals("일반 회원")) {
                sales[1] += cs[i].getTotalPayAmount();
            }else {
                sales[2] += cs[i].getTotalPayAmount();
            }
        }
        System.out.println("일반 고객 매출 : " + sales[0]);
        System.out.println("일반 회원 매출  : " + sales[1]);
        System.out.println("VIP 회원 매출 : " + sales[2]);
    }

    public void print() {
        for(int i = 0; i < customerCount; i++) {
            Customer customer = cs[i];
            System.out.println(customer.calculateDiscount(10000));
            System.out.println(customer.calculateEarnPoint(10000));
        }
    }
}
