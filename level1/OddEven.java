import java.util.*;

public class OddEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Invalid number");
            return;
        }

        int[] even = new int[num];
        int[] odd = new int[num];
        int e = 0, o = 0;

        for (int i = 1; i <= num; i++) {
            if (i % 2 == 0)
                even[e++] = i;
            else
                odd[o++] = i;
        }

        System.out.println("Even:");
        for (int i = 0; i < e; i++)
            System.out.print(even[i] + " ");

        System.out.println("\nOdd:");
        for (int i = 0; i < o; i++)
            System.out.print(odd[i] + " ");
    }
}