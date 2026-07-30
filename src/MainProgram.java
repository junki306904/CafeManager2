import java.util.Scanner;
public class MainProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CafeManager manager = new CafeManager();
        boolean run = true;

        while(run) {
            PrintMenu.printMainMenu();
            int menu = sc.nextInt();
            switch(menu) {
                case 1:
                    manager.addMenu();
                    break;
                case 2:
                    manager.printAllMenuInfo();
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                    System.out.println("종료");
                    run = false;
            }
        }

    }
}
