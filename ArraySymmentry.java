import java.util.Scanner;

public class ArraySymmentry {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int left = 0, right = n - 1;
        boolean symmetric = true;

        while (left < right) {
            if (arr[left] != arr[right]) {
                symmetric = false;
                break;
            }
            left++;
            right--;
        }

        if (symmetric)
            System.out.println("YES");
        else
            System.out.println("NO");

        sc.close();
    }
}