import java.io.*;
import java.util.Scanner;

public class ReadFileDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // File ka path user se lena
            System.out.print("Enter file path: ");
            String filePath = sc.nextLine();

            // FileReader + BufferedReader
            FileReader fr = new FileReader(filePath);
            BufferedReader br = new BufferedReader(fr);

            String line;
            System.out.println("\nReading file content...\n");

            while ((line = br.readLine()) != null) {
                // Split by '#'
                String[] parts = line.split("#");

                if (parts.length == 3) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    String contact = parts[2].trim();

                    System.out.printf("ID: %s | Name: %s | Contact: %s%n", id, name, contact);
                } else {
                    System.out.println("⚠ Invalid line format: " + line);
                }
            }

            // Close resources
            br.close();
            fr.close();
            sc.close();

        } catch (FileNotFoundException e) {
            System.out.println("❌ File not found! Please check the path.");
        } catch (IOException e) {
            System.out.println("❌ Error while reading file: " + e.getMessage());
        }
    }
}
