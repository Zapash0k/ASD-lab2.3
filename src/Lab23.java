import java.util.Scanner;
import java.math.BigInteger;

/**
 * Лабораторна робота 2.3 — Дослідження комбінаторних алгоритмів
 *
 * ─────────────────────────────────────────────────────────────────
 * ЗАВДАННЯ 1 (без повторень):
 *   Розмістити 14 першокурсників на 14 вільних місць у гуртожитку.
 *   Тип вибірки: ПЕРЕСТАНОВКА без повторень
 *   Формула: P(n) = n!
 *   При n = 14: P(14) = 14! = 87 178 291 200
 *
 * ЗАВДАННЯ 2 (з повтореннями):
 *   Шифр із 2 букв (f–p, 11 літер) та 3 цифр (0–9, 10 цифр),
 *   букви та цифри можуть повторюватися.
 *   Тип вибірки: РОЗМІЩЕННЯ з повтореннями
 *   Формула: A'(k, n) = n^k (застосовується окремо до букв і цифр)
 *   Кількість = 11^2 * 10^3 = 121 * 1000 = 121 000
 * ─────────────────────────────────────────────────────────────────
 */
public class Lab23 {

    // ================================================================
    // Допоміжні методи
    // ================================================================

    /** Факторіал через BigInteger (точний результат для великих n) */
    static BigInteger factorial(int n) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    /** Розміщення без повторень: A(n, k) = n! / (n-k)! */
    static BigInteger arrangements(int n, int k) {
        if (k > n) return BigInteger.ZERO;
        return factorial(n).divide(factorial(n - k));
    }

    /** Перестановка без повторень: P(n) = n! */
    static BigInteger permutations(int n) {
        return factorial(n);
    }

    /** Комбінація без повторень: C(n, k) = n! / (k! * (n-k)!) */
    static BigInteger combinations(int n, int k) {
        if (k > n) return BigInteger.ZERO;
        return factorial(n).divide(factorial(k).multiply(factorial(n - k)));
    }

    /** Розміщення з повтореннями: A'(n, k) = n^k */
    static BigInteger arrangementsWithRepeat(int n, int k) {
        return BigInteger.valueOf(n).pow(k);
    }

    /** Комбінація з повтореннями: C'(n, k) = C(n+k-1, k) */
    static BigInteger combinationsWithRepeat(int n, int k) {
        return combinations(n + k - 1, k);
    }

    // ================================================================
    // ЗАВДАННЯ 1 — Перестановка без повторень
    // ================================================================

    static void runTask1() {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Завдання 1: Перестановка без повторень ===");
        System.out.println("Задача: розмістити першокурсників на вільні місця в гуртожитку.");
        System.out.println("Тип вибірки: ПЕРЕСТАНОВКА без повторень  →  P(n) = n!");
        System.out.println();

        System.out.print("Введіть кількість вільних місць (n): ");
        int n = sc.nextInt();

        BigInteger result = permutations(n);

        System.out.println("─────────────────────────────────────");
        System.out.println("P(" + n + ") = " + n + "! = " + result);
        System.out.println("Відповідь: " + result + " способів");
        System.out.println("─────────────────────────────────────");
        System.out.println();
    }

    // ================================================================
    // ЗАВДАННЯ 2 — Розміщення з повтореннями
    // ================================================================

    static void runTask2() {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Завдання 2: Розміщення з повтореннями ===");
        System.out.println("Задача: шифр із 2 букв (f–p) та 3 цифр (0–9), повторення дозволені.");
        System.out.println("Тип вибірки: РОЗМІЩЕННЯ з повтореннями  →  A'(n,k) = n^k");
        System.out.println("Загальна кількість = (кількість букв)^2 × (кількість цифр)^3");
        System.out.println();

        System.out.print("Введіть кількість доступних букв (f–p включно): ");
        int letters = sc.nextInt();  // 11 (f,g,h,i,j,k,l,m,n,o,p)

        System.out.print("Введіть кількість доступних цифр (0–9): ");
        int digits = sc.nextInt();   // 10

        System.out.print("Введіть кількість позицій для букв: ");
        int kLetters = sc.nextInt(); // 2

        System.out.print("Введіть кількість позицій для цифр: ");
        int kDigits = sc.nextInt();  // 3

        BigInteger letterPart = arrangementsWithRepeat(letters, kLetters);
        BigInteger digitPart  = arrangementsWithRepeat(digits,  kDigits);
        BigInteger total      = letterPart.multiply(digitPart);

        System.out.println("─────────────────────────────────────────────────────");
        System.out.println("Букви:  A'(" + letters + ", " + kLetters + ") = "
                + letters + "^" + kLetters + " = " + letterPart);
        System.out.println("Цифри:  A'(" + digits  + ", " + kDigits  + ") = "
                + digits  + "^" + kDigits  + " = " + digitPart);
        System.out.println("Разом:  " + letterPart + " × " + digitPart + " = " + total);
        System.out.println("Відповідь: " + total + " різних шифрів");
        System.out.println("─────────────────────────────────────────────────────");
    }

    // ================================================================
    // ТОЧКА ВХОДУ
    // ================================================================

    public static void main(String[] args) {
        runTask1();
        runTask2();
    }
}