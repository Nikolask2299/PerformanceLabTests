package task4;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) throws FileNotFoundException {
        if (args.length != 1) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        ArrayList<Integer> list = new ArrayList<>();
        int sum = 0;
        try(Scanner sc = new Scanner(new File(args[0]))) {
            while (sc.hasNextInt()) {
                int num = sc.nextInt();
                list.add(num);
                sum += num;
            }
        }

        int cnt = 0;
        int sr = sum / list.size();
        for (int i = 0; i < list.size(); i++) {
            cnt += Math.abs(list.get(i) - sr);
            if (cnt > 20) {
                System.out.println("20 ходов недостаточно для приведения всех элементов массива к одному числу");
                return;
            }
        }

        System.out.println(cnt);
    }
}
