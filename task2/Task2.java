package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) throws FileNotFoundException {
        if (args.length != 2) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        double x0, y0, a, b;
        try (Scanner scanner = new Scanner(new File(args[0]))) {
            x0 = scanner.nextDouble();
            y0 = scanner.nextDouble();
            
            a = scanner.nextDouble();
            b = scanner.nextDouble();
        } 

        try (Scanner scanner = new Scanner(new File(args[1]))) {
            while (scanner.hasNextDouble()) {
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();

                double arg1 = Math.pow((x - x0), 2) / Math.pow(a, 2);
                double arg2 = Math.pow((y - y0), 2) / Math.pow(b, 2);
                double sumarg = arg1 + arg2;

                if (sumarg < 1) {
                    System.out.println(1);
                } else if (sumarg > 1) {
                    System.out.println(2);
                } else {
                    System.out.println(0);
                }
            }
        }
    }
}
