package task2;

import java.io.File;
import java.io.FileNotFoundException;
import java.math.BigDecimal;
import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        double x0 = 0, y0 = 0, a = 0, b = 0;
        try (Scanner scanner = new Scanner(new File(args[0]))) {
            x0 = scanner.nextDouble();
            y0 = scanner.nextDouble();
            
            a = scanner.nextDouble();
            b = scanner.nextDouble();
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден");
        } catch (Exception e) {
            e.printStackTrace();
        }

        try (Scanner scanner = new Scanner(new File(args[1]))) {
            while (scanner.hasNextDouble()) {
                double x = scanner.nextDouble();
                double y = scanner.nextDouble();
                
                BigDecimal arg1 = BigDecimal.valueOf(Math.pow((y - y0), 2) / Math.pow(b, 2));
                BigDecimal sumarg = BigDecimal.valueOf(Math.pow((x - x0), 2) / Math.pow(a, 2)).add(arg1);

                switch (sumarg.compareTo(BigDecimal.valueOf(1))) {
                    case 1 -> System.out.println(2);
                    case 0 -> System.out.println(0);
                    default -> System.out.println(1);
                }
                  
                
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
