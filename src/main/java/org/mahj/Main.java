package org.mahj;

import org.mahj.feelBitLogin.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("******** feelBIT APP ********");
        System.out.println("(1) Create Account | (2) login");

        while (scanner.hasNext()) {
            switch (scanner.next()) {
                case "1":
                    UserCreateAccount.createAccount();
                case "2":
                    UserLogin.login();
            }
        }
    }
}