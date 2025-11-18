package h3;
public class H3_main {
    public static void main(String[] args) {
        int[][]matrix = {
                        {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50, 20, 10, 5, 2, 1},
                        new int[15]
        };

        int input = 6279;

        for (int i = 0; i < matrix[0].length && input > 0; i++) {
            matrix[1][i] = input / matrix[0][i];
            input = input % matrix[0][i];
        }

        for (int i = 0; i < matrix[0].length; i++) {
                System.out.println(matrix[0][i] + " --> " + matrix[1][i] );

        }
        System.out.println();
    }
}