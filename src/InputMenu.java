import java.util.Scanner;
public class InputMenu {
    Scanner sc = new Scanner(System.in);

    public int printMainMenu() {
        System.out.println("================================");
        System.out.println("상속 기반 카페 운영 관리 프로그램");
        System.out.println("================================");
        System.out.println("1. 메뉴 등록");
        System.out.println("2. 전체 메뉴 조회");
        System.out.println("3. 메뉴 검색");
        System.out.println("4. 메뉴 정보 수정");
        System.out.println("5. 메뉴 삭제");
        System.out.println("6. 재고 추가");
        System.out.println("7. 품절 메뉴 조회");
        System.out.println("8. 고객 등록");
        System.out.println("9. 전체 고객 조회");
        System.out.println("10. 고객 검색");
        System.out.println("11. 고객 정보 수정");
        System.out.println("12. 주문하기");
        System.out.println("13. 주문 내역 조회");
        System.out.println("14. 고객별 주문 내역 조회");
        System.out.println("15. 총 매출 조회");
        System.out.println("16. 메뉴별 매출 조회");
        System.out.println("17. 고객별 누적 결제 금액 조회");
        System.out.println("18. 고객 포인트 조회");
        System.out.println("19. 고객 등급별 조회");
        System.out.println("20. 인기 메뉴 조회");
        System.out.println("21. 가격순 메뉴 정렬 조회");
        System.out.println("22. 재고 부족 메뉴 조회");
        System.out.println("23. 고객 등급별 매출 조회");
        System.out.println("24. 부모 타입으로 전체 고객 조회");
        System.out.println("25. 종료");
        System.out.println("================================");
        System.out.print("메뉴 선택 : ");
        return sc.nextInt();
    }

    public int inputMenuNumber() {
        System.out.print("메뉴 번호 : ");
        return sc.nextInt();
    }

    public Menu getMenuInfo(int number) {
        System.out.print("메뉴 이름 : ");
        String name = sc.next();
        System.out.print("카테고리 : ");
        String category = sc.next();
        System.out.print("가격 : ");
        int price = sc.nextInt();
        System.out.print("재고 수량 : ");
        int stock = sc.nextInt();
        return new Menu(number, name, price, stock, category);
    }

    public String inputMenuName() {
        System.out.print("메뉴 이름 : ");
        return sc.next();
    }

    public int inputEditMenuInfo() {
        System.out.println("===================");
        System.out.println("1. 메뉴 이름 : ");
        System.out.println("2. 카테고리 : ");
        System.out.println("3. 메뉴 가격 : ");
        System.out.println("4. 재고 수량 : ");
        System.out.println("====================");
        System.out.print("선택 : ");
        return sc.nextInt();
    }

    public String inputCategory() {
        System.out.print("카테고리 : ");
        return sc.next();
    }

    public int inputPrice() {
        System.out.print("가격 : ");
        return sc.nextInt();
    }

    public int inputStock() {
        System.out.print("재고 수량 : ");
        return sc.nextInt();
    }

    public int inputCustomerType() {
        System.out.println("=========================");
        System.out.println("고객 유형을 선택하세요.");
        System.out.println("=========================");
        System.out.println("1. 일반 고객");
        System.out.println("2. 일반 회원");
        System.out.println("3. VIP 회원");
        System.out.println("=========================");
        System.out.print("선택 : ");
        return sc.nextInt();
    }

    public int inputCustomerNumber() {
        System.out.print("고객 번호 : ");
        return  sc.nextInt();
    }

    public String inputCustomerName() {
        System.out.print("고객 이름 : ");
        return sc.next();
    }

    public int inputOrderAmount() {
        System.out.print("주문 수량 : ");
        return sc.nextInt();
    }

    public int inputPoint() {
        System.out.print("사용할 포인트 : ");
        return sc.nextInt();
    }

    public String inputCustomerTypeName() {
        System.out.print("고객 유형 : ");
        return sc.next();
    }
}

