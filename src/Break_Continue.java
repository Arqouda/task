public class Break_Continue {
    public static void main(String[] args) {
        int i = 0;
        while (true) {
            if (i == 15) {
                break;
            }
            System.out.println(i);
            i++;
        }
        for (int a = 0; a <= 15; a++) {
            //остаток при делении на 2
            if (a % 2 == 0) {
                continue;
            }
            System.out.println(a + 1 + " это четное число");
        }
    }
}
