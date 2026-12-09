import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите сообщение: ");
        String input = scanner.nextLine();

        System.out.println("В какой тип преобразовать? (1 - int, 2 - double, 3 - boolean): ");
        int choice = scanner.nextInt();

        try {
            switch (choice) {
                case 1:
                    int i = Integer.parseInt(input);
                    System.out.println("Результат (int): " + i);
                    break;
                case 2:
                    double d = Double.parseDouble(input);
                    System.out.println("Результат (double): " + d);
                    break;
                case 3:
                    if (!input.equalsIgnoreCase("true") && !input.equalsIgnoreCase("false")) {
                        throw new IllegalArgumentException("Строка не является boolean");
                    }
                    boolean b = Boolean.parseBoolean(input);
                    System.out.println("Результат (boolean): " + b);
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: невозможно преобразовать '" + input + "' в выбранный тип. " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
