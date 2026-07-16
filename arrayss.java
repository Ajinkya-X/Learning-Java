public class arrayss {
    public static void main(String[] args) {

        // int row[] = new int[5];

        // for (int i = 0; i < row.length; i++) {
        // System.out.println(i);

        int[][] jagged = new int[3][];

        jagged[0] = new int[2];
        jagged[1] = new int[3];
        jagged[2] = new int[4];

        jagged[0] = new int[] { 1, 2, 3 };
        jagged[1] = new int[] { 4, 5 };
        jagged[2] = new int[] { 6, 7, 8 };

        System.out.println(jagged.length);

        for (int i = 0; i < jagged.length; i++) {
            for (int j = 0; j < jagged[i].length; j++) {
                System.out.println(jagged[i][j] + " ");
            }
            System.out.println("");
        }

    }
}
