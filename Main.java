import java.util.Scanner;

/**
 * Головний клас для запуску програми.
 */
public class Main {
    /**
     * Точка входу в програму.
     *
     * @param argsi Аргументи командного рядка (не використовуються)
     */
    public static void main(String[] argsi) {
        Scanner skaner = new Scanner(System.in);

        System.out.print("Введіть кількість чисел Фібоначчі (N): ");
        int kilkist = skaner.nextInt();

        FibonacciNumber[] masivchisel = new FibonacciNumber[kilkist];

        System.out.print("Числа Фібоначчі: ");
        for (int i = 0; i < kilkist; i++) {
            masivchisel[i] = new FibonacciNumber(i + 1);
            System.out.print(masivchisel[i].getZnachenna() + (i < kilkist - 1 ? ", " : ""));
        }

        System.out.println("\n");
        System.out.println("Числа Фібоначчі, які можна представити у вигляді w^2 + 1:");

        boolean znahodka = false;
        for (FibonacciNumber odnechislo : masivchisel) {
            if (odnechislo.isW2Plus1()) {
                long korin = (long) Math.sqrt(odnechislo.getZnachenna() - 1);
                System.out.println(odnechislo.getZnachenna() + " = " + korin + "^2 + 1");
                znahodka = true;
            }
        }

        if (!znahodka) {
            System.out.println("Такі числа відсутні.");
        }

        skaner.close();
    }
}
