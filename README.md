# AES File Encryption and Decryption

## Introduction

For my Computer Security CA2 i developed a java application that allows me or other useres to encrypt and decrypt files using AES encryption.

My project uses a menu system where I can choose to encrypt a file, decrypt a file or quit the application. I wanted to keep my application simple and easy to use while making sure it meets the assignment requirements.

## Technologies I Used

For my project, I used:

- NetBeans = to write, run and test my Java code.
- Git and GitHub = to save my work and keep track of changes.

## How My Project Works

I divided my application into different sections to make the code easier to follow and meet the procejt requirements

## 1. Menu System

I created a menu using a (while loop) and a (switch) statement this allows me to select between three options which i will list below:

.Option 1: Encrypt a File.
.Option 2: Decrypt a File.
.Option 3: Quit the Application.

The menu keeps coming/appearing until I choose to exit which is option 3.

## 2. File Encryption

For encryption, I created an (encryptFile) method

I used Java's (KeyGenerator) to generate a random 256-bit AES key, i also used (SecureRandom) to generate a random 16-byte Initialisation Vector (IV).

I used (Cipher) with (AES/CBC/PKCS5Padding) to encrypt the file contents, the encrypted data is then saved into a new file with the (.encrypted) extension.

My application also displays the generated AES key so i can use it later when decrypting the file.

## 3. File Decryption

For decryption i created a (decryptFile) method.

I enter the name of the encrypted file and provide the AES key that was generated during encryption.

I used (Base64) to decode the key and (SecretKeySpec) to create the AES key for decryption, then i used the (Cipher) class to decrypt the file.

The decrypted contents are saved into a new file with the (.decrypted) extension

## 4. Input Validation and Exception Handling

I added input validation and exception handling to make sure my application can deal with incorrect user input.

I included checks for:

  .Empty filenames.
  .Invalid filenames.
  .Empty AES keys.
  .AES keys with an incorrect length.
  .Invalid menu choices.
  .Incorrect AES keys.

I used (try) and (catch) blocks to handle errors and display messages instead of allowing the application to terminate unexpectedly.

 ## Testing My Project

I tested my application using a text file called (test.txt).

I first encrypted the file and checked that a new (.encrypted) file was created, then i opened the encrypted file to check that the original readable text was no longer visible.

After that i used the AES key generated during encryption to decrypt the file, tehn i checked the decrypted file to make sure the original text was restored correctly.

I also tested different situations which include empty filenames, incorrect filenames, empty keys, keys with an invalid length and incorrect keys, then i checked that the application displayed the correct error messages.

## My Development Process

I developed my project using NetBeans and used GitHub to keep track of my progress.

I made eight commits during development with commit messages describing the changes i made while creating the application, this allowed me to keep track of the different stages of my project.

While working on the assignment, i also went through some of my previous Java projects and coursework on Moodle from last year to refresh my memory and remember some of the programming concepts i had already covered.

The encryption and decryption sections took the most time because i had to make sure the files were being encrypted and decrypted correctly, i also spent time testing different inputs and checking that the application handled errors properly.

## My Reflection

Overall i learned more about AES encryption, file handling and Java's security libraries while completing this project.

If i were to continue improving my skills, i would spend more time practising Java and working with encryption and decryption so i could become more confident with the different methods and classes used in my project
and attend classes to gain more knowledge and have a clear understanding of topics.
