public class Multi_arrays {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3};
        System.out.println(numbers[1]);
        int[][] multiNumbers = {{1,2,3},
                                {4,5,6},
                                {7,8,9}};
        for (int i = 0; i < multiNumbers.length; i++) {
            for (int j = 0; j < multiNumbers[i].length; j++) {
                System.out.print(multiNumbers[i][j] + " ");
            }
        }
    }
}
