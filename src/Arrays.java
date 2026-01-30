public class Arrays {
    public static void main(String[] args) {
        int num = 10; //примитив [10]
        int[] numbers = new int[5]; // numbers -> [массив] Ссылочный тип данных
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = i*10;
        }
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
