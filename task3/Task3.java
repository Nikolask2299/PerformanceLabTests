package task3;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.Writer;
import java.util.HashMap;

public class Task3 {
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        if (args.length != 3) {
            System.out.println("Неверное количество аргументов");
            return;
        }

        HashMap<Integer, String> values = new HashMap<>();
        try(FileReader ois = new FileReader(new File(args[0]))) {
            values = parseValues(ois);
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден");
        }
        
        try(FileReader ois = new FileReader(new File(args[1]))) {
            try(FileWriter wrt = new FileWriter(new File(args[2]))) {
                ParseAndWriteTest(ois, wrt, values);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Файл не найден");
        }
    }

    static class Test implements Serializable {
        private int id;
        private String title;
        private String value;
        private Test[] values;

        public Test() {}
        public Test(int id, String title, String value, Test[] values) {
            this.id = id;
            this.title = title;
            this.value = value;
            this.values = values;
        }
    }

    static public HashMap<Integer, String> parseValues(Reader reader) throws IOException {
        BufferedReader br = new BufferedReader(reader);
        HashMap<Integer, String> values = new HashMap<>();
        
        String val = br.readLine();

        while (true) {
            val = br.readLine();
            if (val.contains("id")) {
                String val2 = br.readLine();
                if (val2.contains("value")) {
                    String[] spl1 = val.split(":");
                    String[] spl2 = val2.split(":");
                    if (spl1.length == 2 && spl2.length == 2) {
                        String spl3 = spl1[1].replaceAll(",", "");
                        spl3 = spl3.replaceAll(" ", "");
                        values.put(Integer.valueOf(spl3), spl2[1]);
                    }
                }
            }
            if (val.contains("}]")) {break;}
        }
        return values;
    }


    static public void ParseAndWriteTest(Reader reader, Writer writer, HashMap<Integer, String> values) throws IOException {
        BufferedReader br = new BufferedReader(reader);
        BufferedWriter bw = new BufferedWriter(writer);

        String val = br.readLine();
        bw.write(val + "\n");
        while (true) { 
            val = br.readLine();
            if (val.contains("id")) {
                bw.write(val + "\n");

                String[] spl1 = val.split(":");
                String spl3 = spl1[1].replaceAll(",", "");
                spl3 = spl3.replaceAll(" ", "");
                Integer id = Integer.valueOf(spl3);

                bw.write(br.readLine() + "\n");

                val = br.readLine();
                if (val.contains("value")) {
                    if (values.containsKey(id)) {
                        val = val.replace(" \"\"", values.get(id));
                    }
                }

                bw.write(val + "\n");
                continue;
            }

            bw.write(val + "\n");
            if (val.length() == 1) {break;}
        }

        bw.flush();
    }
}
