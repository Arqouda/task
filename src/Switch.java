import java.util.Scanner;

public class Switch {
    public static void main(String[] args) {
        System.out.println("введи возраст");
        Scanner scanner = new Scanner(System.in);
        String age = scanner.nextLine();
        switch (age) {
            case "ноль":
                System.out.println("ты родился");
                break;
            case "семь":
                System.out.println("ты пошел в школу");
                break;
            case "восемнадцать":
                System.out.println("ты закончил школу");
                break;
            default:
                System.out.println("не одно не подошло");
        }
    }
}
