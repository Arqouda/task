import java.util.Scanner;

public class input {
    public static void main(String[] args) {
        String s = "qweasd";
        String ss = new String("qweasd");

        System.out.println("введите что нибудь");
        Scanner sss = new Scanner(System.in);
        String string = sss.nextLine();
        System.out.println("вы ввели " + string);
    }
}
