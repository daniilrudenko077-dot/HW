import java.util.Scanner;

public class ForTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Оберіть завдання (1-5):");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                for (int i = 1; i <= 100; i++) System.out.println(i);
                break;
            case 2:
                System.out.print("Введіть N: ");
                int n = sc.nextInt();
                int sum = 0;
                for (int i = 1; i <= n; i++) sum += i;
                System.out.println("Сума: " + sum);
                break;
            case 3:
                System.out.print("Введіть число: ");
                int number = sc.nextInt();
                for (int i = 1; i <= 10; i++)
                    System.out.println(number + " * " + i + " = " + (number * i));
                break;
            case 4:
                System.out.print("Введіть A і B: ");
                int a = sc.nextInt();
                int b = sc.nextInt();
                for (int i = a; i <= b; i++)
                    if (i % 2 == 0) System.out.println(i);
                break;
            case 5:
                System.out.print("Введіть натуральне N (до 20): ");
                int f = sc.nextInt();
                long factorial = 1;
                for (int i = 1; i <= f; i++) factorial *= i;
                System.out.println("Факторіал: " + factorial);
                break;
            default:
                System.out.println("Невірний номер завдання.");
        }
    }
}