import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class FileWrite {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (FileWriter fw = new FileWriter("output.txt")) {
            System.out.print("Enter text: ");
            String text = sc.nextLine();

            fw.write(text);
            System.out.println("Written to file");

        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }
}