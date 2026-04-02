import java.util.*;

public class MatrixtoArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int r = sc.nextInt();
        int c = sc.nextInt();

        int[][] matrix = new int[r][c];
        int[] arr = new int[r * c];

        int k = 0;

        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++) {
                matrix[i][j] = sc.nextInt();
                arr[k++] = matrix[i][j];
            }

        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");
    }
}