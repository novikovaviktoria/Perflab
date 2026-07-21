import java.io.*;
import java.util.*;

public class Task4 {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Введите: java-файл из Task4");
            System.exit(1);
        }

        String filename = args[0];
        List<Integer> data = readNumbersFromFile(filename);

        if (data == null || data.isEmpty()) {
            System.err.println("Нет массива в файле");
            System.exit(1);
        }

        Collections.sort(data);
        int median = findMedian(data);
        long moves = calculateMoves(data, median);

        if (moves <= 20) {
            System.out.println(moves);
        } else {
            System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
        }
    }

    private static List<Integer> readNumbersFromFile(String path) {
        List<Integer> result = new ArrayList<>();

        try (Scanner sc = new Scanner(new File(path))) {
            while (sc.hasNextInt()) {
                result.add(sc.nextInt());
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден " + path);
            return null;
        }

        return result;
    }

    private static int findMedian(List<Integer> sorted) {
        int size = sorted.size();
        return sorted.get(size / 2);
    }

    private static long calculateMoves(List<Integer> nums, int target) {
        long sum = 0;
        for (int val : nums) {
            sum += Math.abs(val - target);
        }
        return sum;
    }
}