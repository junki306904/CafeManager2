import java.util.ArrayList;
import java.util.Comparator;

public class CafeManager {

    private ArrayList<Menu> menu = new ArrayList<>();
    private ArrayList<Customer> cs = new ArrayList<>();
    private ArrayList<Order> order = new ArrayList<>();
    private int orderNumberCount = 0;

    public void addMenu(InputMenu m) {
        int number = m.inputMenuNumber();
        for (Menu value : menu) {
            if (value.getNumber() == number) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        Menu newMenu = m.getMenuInfo(number);
        menu.add(newMenu);
        System.out.println("메뉴 등록이 완료되었습니다");
    }

    public void printAllMenuInfo() {
        if (menu.isEmpty()) {
            System.out.println("등록된 상품이 없습니다");
            return;
        }
        for (Menu value : menu) {
            value.printInfo();
        }
    }

    public void findMenuByName(InputMenu m) {
        int count = 0;
        String name = m.inputMenuName();
        for (Menu value : menu) {
            if (value.getName().equals(name)) {
                value.printInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("해당 메뉴를 찾을 수 없습니다");
        }
    }

    public void editMenuInfo(InputMenu m) {
        int number = m.inputMenuNumber();
        int editMenu = m.inputEditMenuInfo();
        for (Menu value : menu) {
            if (value.getNumber() == number) {
                switch (editMenu) {
                    case 1:
                        String name = m.inputMenuName();
                        value.setName(name);
                        break;
                    case 2:
                        String category = m.inputCategory();
                        value.setCategory(category);
                        break;
                    case 3:
                        int price = m.inputPrice();
                        value.setPrice(price);
                        break;
                    case 4:
                        int stock = m.inputStock();
                        value.setStock(stock);
                        value.updateSoldOut();
                        break;
                }
                System.out.println("메뉴정보 수정이 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void deleteMenu(InputMenu m) {
        int number = m.inputMenuNumber();
        for(int i = 0; i < menu.size(); i++) {
            if(menu.get(i).getNumber() == number) {
                menu.remove(i);
                System.out.println("메뉴 삭제가 완료되었습니다");
                return;
             }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void addStock(InputMenu m) {
        int number = m.inputMenuNumber();
        for (Menu value : menu) {
            if (value.getNumber() == number) {
                value.addStock(m.inputStock());
                System.out.println("재고 추가가 완료되었습니다");
                return;
            }
        }
        System.out.println("해당 메뉴를 찾을 수 없습니다");
    }

    public void soldOutMenu() {
        if (menu.isEmpty()) {
            System.out.println("품절 메뉴가 없습니다");
        }
        for (Menu value : menu) {
            if (value.isSoldOut()) {
                value.printInfo();
            }
        }
    }

    public void addCustomer(InputMenu m) {
        int csType = m.inputCustomerType();
        int csNumber = m.inputCustomerNumber();
        for (Customer c : cs) {
            if (c.getCsNumber() == csNumber) {
                System.out.println("이미 등록된 번호입니다");
                return;
            }
        }
        String csName = m.inputCustomerName();
        if (csType == CustomerType.NORMAL_CUSTOMER) {
            cs.add(new NormalCustomer(csNumber, csName));
        } else if (csType == CustomerType.MEMBER_CUSTOMER) {
            cs.add(new MemberCustomer(csNumber, csName));
        } else if (csType == CustomerType.VIP_CUSTOMER) {
            cs.add(new VipCustomer(csNumber, csName));
        }
        System.out.println("고객 등록이 완료되었습니다");
    }

    public void printAllCustomerInfo() {
        if (cs.isEmpty()) {
            System.out.println("등록된 고객이 없습니다");
            return;
        }
        for (Customer c : cs) {
            c.printInfo();
        }
    }

    public void findCustomerByNumber(InputMenu m) {
        int number = m.inputCustomerNumber();
        for (Customer c : cs) {
            if (c.getCsNumber() == number) {
                c.printInfo();
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void editCustomerInfo(InputMenu m) {
        int number = m.inputCustomerNumber();
        for (Customer c : cs) {
            if (c.getCsNumber() == number) {
                c.setCsName(m.inputCustomerName());
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void getOrder(InputMenu m) {
        int csNumber = m.inputCustomerNumber();
        int point = 0;
        for (int i = 0; i < cs.size(); i++) {
            if (cs.get(i).getCsNumber() == csNumber) {
                int menuNumber = m.inputMenuNumber();
                for (Menu value : menu) {
                    if (menu.get(i).getNumber() == menuNumber) {
                        if (menu.get(i).isSoldOut()) {
                            System.out.println("해당 메뉴는 품절되었습니다");
                            return;
                        }
                        int amount = m.inputOrderAmount();
                        if (amount > value.getStock()) {
                            System.out.println("재고가 부족합니다");
                            return;
                        } else if (amount <= 0) {
                            System.out.println("주문 수량은 1개 이상이어야 합니다");
                            return;
                        }
                        int totalBeforePayment = value.getPrice() * amount;
                        System.out.println("주문 전 금액 : " + totalBeforePayment);

                        while (true) {
                            point = m.inputPoint();
                            if (point <= cs.get(i).getPoint()) {
                                break;
                            }
                            System.out.println("보유 포인트가 부족합니다");
                        }
                        int total = totalBeforePayment - cs.get(i).calculateDiscount(totalBeforePayment)
                                - point;
                        value.reduceStock(amount);
                        cs.get(i).addPoint(cs.get(i).calculateEarnPoint(totalBeforePayment));
                        cs.get(i).updateTotalPayment(total);
                        order.add(new Order(orderNumberCount++, cs.get(i), value, amount, totalBeforePayment, cs.get(i).calculateDiscount(totalBeforePayment),
                                point, total, cs.get(i).calculateEarnPoint(totalBeforePayment)));
                        System.out.println("주문이 완료되었습니다");
                        System.out.println("메뉴 명 : " + value.getName());
                        System.out.println("주문 수량 : " + amount);
                        System.out.println("할인 금액 : " + cs.get(i).calculateDiscount(totalBeforePayment));
                        System.out.println("사용 포인트 : " + point);
                        System.out.println("최종 결제 금액 : " + total);
                        System.out.println("적립 포인트 : " + cs.get(i).calculateEarnPoint(totalBeforePayment));
                        return;
                    }
                }
                System.out.println("해당 메뉴를 찾을 수 없습니다");
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void printAllOrderInfo() {
        if (order.isEmpty()) {
            System.out.println("등록된 주문이 없습니다");
        }
        for (Order value : order) {
            value.printOrderInfo();
        }
    }

    public void findOrderByCsNumber(InputMenu m) {
        int number = m.inputCustomerNumber();
        for (Order value : order) {
            if (value.getCsNumber() == number) {
                value.printOrderInfo();
                return;
            }
        }
        System.out.println("주문 내역을 찾을 수 없습니다");
    }

    public void totalSales() {
        int total = 0;
        for (Order value : order) {
            total += value.getTotalBeforePayment();
        }
        System.out.println("총 매출 : " + total);
    }

    public void salesByMenu() {
        if (order.isEmpty()) {
            System.out.println("주문내역이 없습니다");
            return;
        }
        String[] m = new String[menu.size()];
        int[] amount = new int[menu.size()];
        int[] sales = new int[menu.size()];
        for (Order value : order) {
            for (int j = 0; j < menu.size(); j++) {
                if (value.getMenuName().equals(menu.get(j).getName())) ;
                m[j] = menu.get(j).getName();
            }
        }
        for (Order value : order) {
            for (int j = 0; j < m.length; j++) {
                if (value.getMenuName().equals(m[j])) {
                    amount[j] += value.getOrderAmount();
                }
            }
        }
        for (Order value : order) {
            for (int j = 0; j < m.length; j++) {
                if (value.getMenuName().equals(m[j])) {
                    sales[j] += value.getTotalBeforePayment();
                }
            }
        }
        for (int i = 0; i < m.length; i++) {
            System.out.println(m[i] + "- 판매 수량 : " + amount[i] + "개, 매출 : " + sales[i] + "원");
        }
    }

    public void payAmountByCustomer() {
        if (cs.isEmpty()) {
            System.out.println("등록된 고객이 없습니다");
        }
        for (Customer c : cs) {
            System.out.println(c.getCsName() + " - 누적 결제 금액 : " + c.getTotalPayAmount());
        }
    }

    public void customerPoint(InputMenu m) {
        int number = m.inputCustomerNumber();
        for (Customer c : cs) {
            if (c.getCsNumber() == number) {
                System.out.println(c.getCsName() + "님의 보유 포인트 : " + c.getPoint());
                return;
            }
        }
        System.out.println("해당 고객을 찾을 수 없습니다");
    }

    public void findCustomerByType(InputMenu m) {
        int count = 0;
        String type = m.inputCustomerTypeName();
        for (Customer c : cs) {
            if (c.getCsType().equals(type)) {
                c.printInfo();
                count++;
            }
        }
        if(count == 0) {
            System.out.println("해당 등급의 고객을 찾을 수 없습니다");
        }
    }

    public void bestMenu() {
        if (order.isEmpty()) {
            System.out.println("주문내역이 없습니다");
        }
        int best = 0;
        for (Order value : order) {
            if (value.getOrderAmount() > best) {
                best = value.getOrderAmount();
            }
        }
        for (Order value : order) {
            if (value.getOrderAmount() == best) {
                System.out.println(value.getMenuName());
            }
        }
    }

    public void sortByPrice() {
        menu.sort(new Comparator<Menu>() {
            @Override
            public int compare(Menu o1, Menu o2) {
                return Integer.compare(o1.getPrice(), o2.getPrice());
            }
        });
        for(Menu value : menu) {
            System.out.println(value.getName());
        }

    }

    public void lowStockMenu() {
        int count = 0;
        for (Menu value : menu) {
            if (value.getStock() <= 5) {
                System.out.println(value.getName());
                count++;
            }
        }
        if (count == 0) {
            System.out.println("재고 부족 메뉴가 없습니다");
        }
    }

    public void salesByType() {
        int[] sales = new int[3];
        for (Customer c : cs) {
            if (c.getCsType().equals("일반 고객")) {
                sales[0] += c.getTotalPayAmount();
            } else if (c.getCsType().equals("일반 회원")) {
                sales[1] += c.getTotalPayAmount();
            } else {
                sales[2] += c.getTotalPayAmount();
            }
        }
        System.out.println("일반 고객 매출 : " + sales[0]);
        System.out.println("일반 회원 매출  : " + sales[1]);
        System.out.println("VIP 회원 매출 : " + sales[2]);
    }

    public void print() {
        for (Customer customer : cs) {
            System.out.println(customer.calculateDiscount(10000));
            System.out.println(customer.calculateEarnPoint(10000));
        }
    }
}
