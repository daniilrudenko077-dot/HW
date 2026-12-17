import java.util.Scanner;

public class DoWhileTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Оберіть завдання (1-5):");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                int n;
                do {
                    System.out.print("Введіть додатне число: ");
                    n = sc.nextInt();
                } while (n <= 0);
                System.out.println("Число: " + n);
                break;
            case 2:
                char again;
                do {
                    System.out.print("Введіть два числа: ");
                    double a = sc.nextDouble();
                    double b = sc.nextDouble();
                    System.out.println("1. +  2. -  3. *  4. /");
                    int op = sc.nextInt();
                    switch (op) {
                        case 1: System.out.println(a + b); break;
                        case 2: System.out.println(a - b); break;
                        case 3: System.out.println(a * b); break;
                        case 4:
                            if (b != 0) System.out.println(a / b);
                            else System.out.println("На нуль ділити не можна.");
                            break;
                        default: System.out.println("Невідома операція.");
                    }
                    System.out.print("Продовжити? (y/n): ");
                    again = sc.next().charAt(0);
                } while (again == 'y' || again == 'Y');
                break;
            case 3:
                int menu;
                do {
                    System.out.println("1 - Привітання");
                    System.out.println("2 - Інформація про програму");
                    System.out.println("3 - Вихід");
                    menu = sc.nextInt();
                    switch (menu) {
                        case 1: System.out.println("Привіт!"); break;
                        case 2: System.out.println("Це навчальна програма."); break;
                        case 3: System.out.println("Вихід."); break;
                        default: System.out.println("Невірний пункт меню.");
                    }
                } while (menu != 3);
                break;
            case 4:
                String password;
                do {
                    System.out.print("Введіть пароль: ");
                    password = sc.next();
                } while (!password.equals("12345"));
                System.out.println("Доступ дозволено");
                break;
            case 5:
                int secret = 50;
                int guess;
                int attempts = 0;
                do {
                    System.out.print("Вгадайте число від 1 до 100: ");
                    guess = sc.nextInt();
                    attempts++;
                    if (guess < secret) System.out.println("Потрібно більше.");
                    else if (guess > secret) System.out.println("Потрібно менше.");
                } while (guess != secret);
                System.out.println("Вгадали! Кількість спроб: " + attempts);
                break;
            default:
                System.out.println("Невірний номер завдання.");
        }
    }
}