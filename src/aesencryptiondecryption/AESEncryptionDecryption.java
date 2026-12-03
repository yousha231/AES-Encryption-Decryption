package aesencryptiondecryption;

import java.util.Scanner;

public class AESEncryptionDecryption {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean running = true;

        while (running) {

            System.out.println("\n===== AES FILE ENCRYPTION =====");
            System.out.println("1. Encrypt a File");
            System.out.println("2. Decrypt a File");
            System.out.println("3. Quit");
            System.out.print("Enter your choice: ");

            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("Encryption selected.");
                    break;

                case "2":
                    System.out.println("Decryption selected.");
                    break;

                case "3":
                    System.out.println("Exit application.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1, 2 or 3.");
                    break;
            }
        }

        input.close();
    }
}