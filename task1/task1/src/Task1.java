import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Ошибка: требуется 4 аргумента: n1 m1 n2 m2");
            return;
        }

        int n1, m1, n2, m2;
        try {
            n1 = Integer.parseInt(args[0]);
            m1 = Integer.parseInt(args[1]);
            n2 = Integer.parseInt(args[2]);
            m2 = Integer.parseInt(args[3]);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка: аргументы должны быть целыми числами.");
            return;
        }

        if (n1 <= 0 || m1 <= 0 || n2 <= 0 || m2 <= 0) {
            System.out.println("Ошибка: все числа должны быть положительными.");
            return;
        }

        String path1 = getPath(n1, m1);
        String path2 = getPath(n2, m2);

        System.out.println(path1 + path2);
    }

    static String getPath(int n, int m) {
        String result = "1";
        int current = 1;

        while (true) {
            int next = current + m - 1;

            if (next > n) {
                next = next % n;
                if (next == 0) {
                    next = n;
                }
            }

            if (next == 1) {
                break;
            }

            result += next;
            current = next;
        }

        return result;
    }
}