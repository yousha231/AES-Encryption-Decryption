package aesencryptiondecryption;

import java.util.Scanner;
import java.io.IOException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.SecureRandom;
import java.util.Base64;
import java.security.GeneralSecurityException;
import javax.crypto.spec.SecretKeySpec;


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
                    decryptFile(input);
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
            
            
            if (fileName.isEmpty()) {
                System.out.println("Filename can't be empty, please enter a file name");
                return;
            }
            
            try {
                byte[] fileData = Files.readAllBytes(Path.of(fileName));
                KeyGenerator keyGen = KeyGenerator.getInstance("AES");
                keyGen.init(256);
                SecretKey secretKey = keyGen.generateKey();
                byte[] iv = new byte [16];
                new SecureRandom().nextBytes(iv);
                String encodedKey = Base64.getEncoder().encodeToString(secretKey.getEncoded());

Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
cipher.init(Cipher.ENCRYPT_MODE, secretKey, new IvParameterSpec(iv));

byte[] encryptedData = cipher.doFinal(fileData);

byte[] output = new byte[iv.length + encryptedData.length];

System.arraycopy(iv, 0, output, 0, iv.length);
System.arraycopy(encryptedData, 0, output, iv.length, encryptedData.length);

Files.write(Path.of(fileName + ".encrypted"), output);

System.out.println("Your AES key: " + encodedKey);
System.out.println("File encrypted successfully!");
System.out.println("Encrypted file: " + fileName + ".encrypted");
                
            } catch (IOException e) {
                  System.out.println("File not found or cannot be read.");
            }
            
            catch (GeneralSecurityException e) {
                System.out.println("Encryption Error:"+ e.getMessage());
            
            }
        }
        
        public static void decryptFile(Scanner input) {
            System.out.println("Enter the name of the encrypted file");
            String fileName = input.nextLine();
            
            if (fileName.isEmpty()) {
                System.out.println("Filename can't be empty, please enter a file name");
                return;
            }
            
            System.out.println("Enter your AES key");
            String encodedKey=input.nextLine();
            
            if (encodedKey.isEmpty()) {
                System.out.println("AES key can't be empty");
                return;
            }
            
            try  {
                byte [] fileData = Files.readAllBytes(Path.of(fileName));
                
                if (fileData.length <32) {
                    System.out.println("Invalid encrypted file");
                    return;
                }
                
                byte[] iv= new byte[16];
                System.arraycopy(fileData,0,iv,0,16);
                
                byte [] encryptedData = new byte[fileData.length -16];
                System.arraycopy(fileData, 16, encryptedData, 0, encryptedData.length);
                
                byte [] keyBytes = Base64.getDecoder().decode(encodedKey);
                if (keyBytes.length!=32) {
                    System.out.println("Invalid AES key, please enter a valid key");
                    return;
                }
                SecretKey secretKey = new SecretKeySpec(keyBytes, "AES");
                
                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                cipher.init(Cipher.DECRYPT_MODE,secretKey,new IvParameterSpec(iv));
                
                byte [] decryptedData= cipher.doFinal(encryptedData);
                
                Files.write(Path.of(fileName + ".decrypted"),decryptedData);
                
                System.out.println("File has been decrypted sucessflly");
                System.out.println("Decrypted file:" + fileName +"decrypted");
                
            } catch (IOException e) {
                System.out.println("File not found or cannot be read.");
                
            } catch (GeneralSecurityException |IllegalArgumentException e) {
                System.out.println("Decryption not successful, check your AES key or file.");
            }
        }
    }
