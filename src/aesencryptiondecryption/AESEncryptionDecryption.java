package aesencryptiondecryption;

import java.util.Scanner;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Base64;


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
                    encryptFile(input);
                    break;

                case "2":
                    System.out.println("Decryption selected");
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
        
        public static void encryptFile (Scanner input) {
        
            System.out.println("Enter the name of file you want to encrypt");
            
            String fileName=input.nextLine();
            
            try {
                byte[] fileData = Files.readAllBytes(Path.of(fileName));
                System.out.println("File loaded!");
                
            } catch (IOException e) {
                  System.out.println("Error reading File" + e.getMessage());
            }
        }
    }
