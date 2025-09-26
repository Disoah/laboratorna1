/**
 * Клас для роботи з числами Фібоначчі.
 */
public class FibonacciNumber {
    /** Номер числа у послідовності */
    private int nomer;

    /** Значення числа Фібоначчі */
    private long znachenna;

    /**
     * Конструктор класу.
     *
     * @param nomer Номер числа у послідовності
     */
    public FibonacciNumber(int nomer) {
        this.nomer = nomer;
        this.znachenna = obchyslytyFibonachchi(nomer);
    }

    /**
     * Обчислює число Фібоначчі за заданим номером.
     *
     * @param n Номер числа
     * @return Значення числа Фібоначчі
     */
    private long obchyslytyFibonachchi(int n) {
        if (n <= 0) return 0;
        if (n == 1 || n == 2) return 1;
        long pershazminna = 1, drugazminna = 1;
        for (int i = 3; i <= n; i++) {
            long nastupne = pershazminna + drugazminna;
            pershazminna = drugazminna;
            drugazminna = nastupne;
        }
        return drugazminna;
    }

    /**
     * Повертає номер числа.
     *
     * @return Номер числа
     */
    public int getNomer() {
        return nomer;
    }

    /**
     * Повертає значення числа.
     *
     * @return Значення числа Фібоначчі
     */
    public long getZnachenna() {
        return znachenna;
    }

    /**
     * Перевіряє, чи можна представити число у вигляді w^2 + 1.
     *
     * @return true, якщо число можна представити як w^2 + 1, інакше false
     */
    public boolean isW2Plus1() {
        long kvadrat = znachenna - 1;
        long korin = (long) Math.sqrt(kvadrat);
        return korin * korin == kvadrat && korin >= 0;
    }
}
