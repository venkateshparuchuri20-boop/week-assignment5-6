import java.util.*;

public class DigitFrequencyArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take input
        int num = sc.nextInt();

        // Step 2: Count digits
        int temp = num;
        int count = 0;

        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Step 3: Store digits in array
        int[] digits = new int[count];
        temp = num;

        for (int i = 0; i < count; i++) {
            digits[i] = temp % 10;
            temp /= 10;
        }

        // Step 4: Frequency array
        int[] freq = new int[10];

        for (int i = 0; i < count; i++) {
            int d = digits[i];
            freq[d]++;
        }

        // Step 5: Display result
        System.out.println("Digit Frequencies:");

        for (int i = 0; i < 10; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " -> " + freq[i]);
            }
        }
    }
}