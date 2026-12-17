import java.util.Scanner;

public class WhileTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Оберіть завдання (1-5):");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.print("Введіть N: ");
                int n = sc.nextInt();
                while (n >= 1) {
                    System.out.println(n);
                    n--;
                }
                break;
            case 2:
                System.out.print("Введіть додатне число: ");
                int value = sc.nextInt();
                int digitSum = 0;
                while (value > 0) {
                    digitSum += value % 10;
                    value /= 10;
                }
                System.out.println("Сума цифр: " + digitSum);
                break;
            case 3:
                System.out.print("Введіть натуральне число: ");
                int number = sc.nextInt();
                int count = 0;
                while (number > 0) {
                    count++;
                    number /= 10;
                }
                System.out.println("Кількість цифр: " + count);
                break;
            case 4:
                System.out.print("Введіть N: ");
                int limit = sc.nextInt();
                int x = 1;
                while (x <= limit) {
                    System.out.println(x);
                    x *= 2;
                }
                break;
            case 5:
                int secret = 25;
                int guess = 0;
                while (guess != secret) {
                    System.out.print("Вгадайте число: ");
                    guess = sc.nextInt();
                    if (guess < secret) System.out.println("Загадане число більше.");
                    else if (guess > secret) System.out.println("Загадане число менше.");
                }
                System.out.println("Ви вгадали!");
                break;
            default:
                System.out.println("Невірний номер завдання.");
        }
    }
}