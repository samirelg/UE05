package p3;

public class P3_main {
    public static void main(String[] args) {
        int gesamtSumme = 0;
        int[][]matrix = {
                        {1, 2, 3},
                        {4, 5, 6},
                        {7, 8, 9}
                                };

        int[][]matrix_gedreht = new int[3][3];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                gesamtSumme = gesamtSumme + matrix[i][j];

                matrix_gedreht[j][2-i] = matrix[i][j];
                matrix[i][j]++;
                System.out.print(matrix[i][j] + " ");
            }
        System.out.println();
        }

        System.out.println();
        System.out.println(gesamtSumme);
        System.out.println();

        for (int k = 0; k < matrix_gedreht.length; k++) {
            for (int l = 0; l < matrix_gedreht[k].length; l++) {
                System.out.print(matrix_gedreht[k][l] + " ");
            }
        System.out.println();
        }
    }
}