public class MainProgram {
    public static void main(String[] args) {
        CafeManager manager = new CafeManager();
        InputMenu getMenu = new InputMenu();
        boolean run = true;

        while(run) {
            int inputMenu = getMenu.printMainMenu();
            switch(inputMenu) {
                case 1:
                    manager.addMenu(getMenu);
                    break;
                case 2:
                    manager.printAllMenuInfo();
                    break;
                case 3:
                    manager.findMenuByName(getMenu);
                    break;
                case 4:
                    manager.editMenuInfo(getMenu);
                    break;
                case 5:
                    manager.deleteMenu(getMenu);
                    break;
                case 6:
                    manager.addStock(getMenu);
                    break;
                case 7:
                    manager.soldOutMenu();
                    break;
                case 8:
                    manager.addCustomer(getMenu);
                    break;
                case 9:
                    manager.printAllCustomerInfo();
                    break;
                case 10:
                    manager.findCustomerByNumber(getMenu);
                    break;
                case 11:
                    manager.editCustomerInfo(getMenu);
                    break;
                case 12:
                    manager.getOrder(getMenu);
                    break;
                case 13:
                    manager.printAllOrderInfo();
                    break;
                case 14:
                    manager.findOrderByCsNumber(getMenu);
                    break;
                case 15:
                    manager.totalSales();
                    break;
                case 16:
                    manager.salesByMenu();
                    break;
                case 17:
                    manager.payAmountByCustomer();
                    break;
                case 18:
                    manager.customerPoint(getMenu);
                    break;
                case 19:
                    manager.findCustomerByLevel(getMenu);
                    break;
                case 20:
                    manager.bestMenu();
                    break;
                case 21:
                    manager.sortByPrice();
                    break;
                case 22:
                    manager.lowStockMenu();
                    break;
                case 23:
                    manager.salesByLevel();
                    break;
                case 24:
                    manager.print();
                    break;
                case 25:
                    System.out.println("종료");
                    run = false;
            }
        }

    }
}
