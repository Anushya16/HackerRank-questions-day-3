import java.util.Scanner;

public class PositionalDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        long evenSum = 0;
        long oddSum = 0;

        for (int i = 0; i < n; i++) {
            int num = sc.nextInt();

            if (i % 2 == 0)
                evenSum += num;
            else
                oddSum += num;
        }

        System.out.println(evenSum - oddSum);

        sc.close();
    }
}