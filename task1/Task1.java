package task1;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task1 {

   static class CircleMass implements Callable<String> {
        private final int n;
        private final int m;

        public CircleMass(int n, int m) {
            this.n = n;
            this.m = m;
        }

        @Override
        public String call() throws Exception {
            ArrayList<Integer> arr = new ArrayList<>();
            arr.add(1);

            while (true) {
                int x = arr.getLast() + m - 1;
                if (x > n) {
                    if (x - n == 1){break;}
                    arr.add(x - n);
                } else {
                    if (x == 1){break;}
                    arr.add(x);
                }
            }
            
            StringBuilder sb = new StringBuilder();
            for (int i : arr) {
                sb.append(i);
            }
            return sb.toString();
        }
    }


    public static void main(String[] args) throws Exception {
         if (args.length < 4) {
            System.out.println("Недостаточно аргументов");
            return;
        }

        int[] arr = new int[args.length];
        for (int i = 0; i < args.length; i++) {
            arr[i] = Integer.parseInt(args[i]);
        }

        CircleMass task1 = new CircleMass(arr[0], arr[1]);
        CircleMass task2 = new CircleMass(arr[2], arr[3]);

        ExecutorService executor = Executors.newFixedThreadPool(2);
    
        Future<String> future1 = executor.submit(task1);
        Future<String> future2 = executor.submit(task2);

        System.out.println(future1.get() + future2.get());
       
        executor.shutdown();
    }
}