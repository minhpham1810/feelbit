//package org.mahj;
//
//import org.mahj.feelBitLogin.*;
//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        MongoLogin loginService = new MongoLogin();
//        Scanner scanner = new Scanner(System.in);
//
//        while (true) {
//            System.out.println("\nChoose an option:");
//            System.out.println("1. Create Account");
//            System.out.println("2. Login");
//            System.out.println("3. Exit");
//            int choice = scanner.nextInt();
//            scanner.nextLine(); // Consume newline
//
//            if (choice == 3) {
//                MongoDBConnect.closeConnection();
//                System.out.println("Exiting...");
//                break;
//            }
//
//            System.out.print("Enter username: ");
//            String username = scanner.nextLine();
//            System.out.print("Enter password: ");
//            String password = scanner.nextLine();
//
//            switch (choice) {
//                case 1:
//                    loginService.createAccount(username, password);
//                    break;
//                case 2:
//                    loginService.login(username, password);
//                    break;
//                default:
//                    System.out.println("Invalid choice. Try again.");
//            }
//        }
//        scanner.close();
//    }
//}


package org.mahj;

import org.mahj.feelBitLogin.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        UserAccount loginService = new UserAccount();
        Scanner scanner = new Scanner(System.in);

        System.out.println("\nChoose an option:");
        System.out.println("1. Create Account");
        System.out.println("2. Login");
        System.out.println("3. Exit");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        if (choice == 3) {
            MongoDBConnect.closeConnection();
            System.out.println("Exiting...");
            return;
        }

        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        switch (choice) {
            case 1:
                loginService.createAccount(username, password);
                break;
            case 2:
                loginService.login(username, password);
                break;
            default:
                System.out.println("Invalid choice. Try again.");
        }

    }
}

