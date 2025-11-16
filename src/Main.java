import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===============================");
        System.out.println(" Huffman File Compressor Tool ");
        System.out.println("===============================");
        System.out.println("1. Compress");
        System.out.println("2. Decompress");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // consume newline

        try {
            if (choice == 1) {
                System.out.print("Enter file name to compress: ");
                String inputFile = sc.nextLine();
                Compressor.compress(inputFile, "output.huf");
            } else if (choice == 2) {
                System.out.print("Enter compressed file name: ");
                String inputFile = sc.nextLine();
                Decompressor.decompress(inputFile, "decompressed.txt");
            } else {
                System.out.println("Invalid choice.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        sc.close();
    }
}
