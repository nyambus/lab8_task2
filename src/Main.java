import java.io.*;

public class Main {
    public static void main(String[] args) {
        try {
            File f1 = new File("numIsh.txt");
            f1.createNewFile();
            DataOutputStream wr = new DataOutputStream(new FileOutputStream(f1.getAbsolutePath()));
            wr.writeUTF("Строка 1 (удалить)");
            wr.writeUTF("Строка 2 (сохранить)");
            wr.writeDouble(3.14);
            wr.writeDouble(-1.5);
            wr.writeDouble(0.01);
            wr.writeDouble(-100.0);
            wr.writeDouble(42.0);
            wr.flush();
            wr.close();
            File f2 = new File("numRez.txt");
            f2.createNewFile();
            DataInputStream rd = new DataInputStream(new FileInputStream(f1.getAbsolutePath()));
            wr = new DataOutputStream(new FileOutputStream(f2.getAbsolutePath()));
            try {
                rd.readUTF();
                String str2 = rd.readUTF();
                wr.writeUTF(str2);

                for (int i = 0; i < 5; i++) {
                    double num = rd.readDouble();
                    if (num > 0) {
                        wr.writeDouble(num);
                    }
                }
            } catch (EOFException e) {
            }
            wr.flush();
            wr.close();
            rd.close();
            DataInputStream check = new DataInputStream(new FileInputStream(f2.getAbsolutePath()));
            try {
                System.out.println(check.readUTF());
                while (true) {
                    System.out.println(check.readDouble());
                }
            } catch (EOFException e) {
            }
            check.close();
        } catch (IOException e) {
            System.out.println("Ошибка ввода-вывода: " + e);
        }
    }
}
