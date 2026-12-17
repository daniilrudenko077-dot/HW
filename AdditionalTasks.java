import java.util.Scanner;

public class AdditionalTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введіть N: ");
        int n = sc.nextInt();

        System.out.println("Варіант 1 - for:");
        int sumFor = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(i);
                sumFor += i;
            }
        }
        System.out.println("Сума: " + sumFor);

        System.out.println("Варіант 2 - while:");
        int sumWhile = 0;
        int j = 1;
        while (j <= n) {
            if (j % 3 == 0 && j % 5 == 0) {
                System.out.println(j);
                sumWhile += j;
            }
            j++;
        }
        System.out.println("Сума: " + sumWhile);

        System.out.println("Варіант 3 - do while:");
        int sumDoWhile = 0;
        int k = 1;
        if (n >= 1) {
            do {
                if (k % 3 == 0 && k % 5 == 0) {
                    System.out.println(k);
                    sumDoWhile += k;
                }
                k++;
            } while (k <= n);
        }
        System.out.println("Сума: " + sumDoWhile);
    }
}