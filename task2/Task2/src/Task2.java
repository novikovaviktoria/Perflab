import java.io.*;
import java.util.*;

public class Task2 {

    private static final double EPSILON = 1e-9;

    public static void main(String[] args) {
        // Проверяем количество аргументов
        if (args.length != 2) {
            System.out.println("Ошибка: нужно передать 2 имени файла!");
            return;
        }

        String ellipseFileName = args[0];
        String pointsFileName = args[1];

        double[] ellipse = readEllipse(ellipseFileName);
        if (ellipse == null) {
            return;
        }

        ArrayList<double[]> pointsList = readPoints(pointsFileName);
        if (pointsList == null) {
            return;
        }

        for (int i = 0; i < pointsList.size(); i++) {
            double[] currentPoint = pointsList.get(i);
            double x = currentPoint[0];
            double y = currentPoint[1];

            int result = checkPosition(x, y, ellipse[0], ellipse[1], ellipse[2], ellipse[3]);

            System.out.println(result);
        }
    }

    // Метод читает 4 числа из файла эллипса
    public static double[] readEllipse(String fileName) {
        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);

            if (scanner.hasNextDouble()) {
                double cx = scanner.nextDouble();
                double cy = scanner.nextDouble();
                double rx = scanner.nextDouble();
                double ry = scanner.nextDouble();

                double[] result = new double[4];
                result[0] = cx;
                result[1] = cy;
                result[2] = rx;
                result[3] = ry;

                return result;
            } else {
                System.out.println("Ошибка: в файле эллипса нет чисел");
                return null;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл " + fileName + " не найден");
            return null;
        }
    }

    public static ArrayList<double[]> readPoints(String fileName) {
        ArrayList<double[]> list = new ArrayList<>();

        try {
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextDouble()) {
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();

                double[] point = new double[2];
                point[0] = x;
                point[1] = y;

                list.add(point);
            }
            return list;
        } catch (FileNotFoundException e) {
            System.out.println("Ошибка: файл " + fileName + " не найден");
            return null;
        }
    }

    public static int checkPosition(double x, double y, double cx, double cy, double rx, double ry) {
        double dx = (x - cx) / rx;
        double dy = (y - cy) / ry;

        double sum = (dx * dx) + (dy * dy);

        if (Math.abs(sum - 1.0) < EPSILON) {
            return 0; // точка на границе
        } else {
            if (sum < 1.0) {
                return 1; // точка внутри
            } else {
                return 2; // точка снаружи
            }
        }
    }
}
