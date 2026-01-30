public class Arrays_of_strings {
    public static void main(String[] args) {
        int[] numbers = new int[5];
        String[] strings = new String[3];
        strings[0] = "Hello";
        strings[1] = "Goodbye";
        strings[2] = "Java";
        for(String str: strings){
            System.out.println(str.toLowerCase());
        }
        System.out.println(strings[0]);

        int value = 0;

    }
}
