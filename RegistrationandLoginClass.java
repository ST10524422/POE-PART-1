/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationandloginclass;

/**
 *
 * @author Student
 */
import java.util.Scanner;

public class RegistrationandLoginClass {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Login auth = new Login();

        System.out.println("--- REGISTRATION ---");
        System.out.print("Enter First Name: ");
        String fName = input.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lName = input.nextLine();
            
        String user = "";
        while (true) {
            System.out.print("Enter Username: ");
            user = input.nextLine();
            if (auth.checkUserName(user)) {
                System.out.println("Username successfully captured");
                break; 
            } else {
                System.out.println("The username is incorrectly formatted. Please ensure that your username contains an underscore and is no more than 5 characters in length.");
            }
        }
                
        String pass = "";
        while (true) {
            System.out.print("Enter Password: ");
            pass = input.nextLine();
            if (auth.checkPasswordComplexity(pass)) {
                System.out.println("Password successfully captured");
                break; 
            } else {
                System.out.println("The password does not meet the complexity requirements.");
            }
        }
        
        System.out.print("Enter South African Cell Number: ");
        String cell = input.nextLine();
        
        String regStatus = auth.registerUser(user, pass, cell);
        System.out.println("\n" + regStatus);

        if (regStatus.contains("successfully")) {
            System.out.println("\n--- LOGIN ---");
                        
            boolean isSuccessful = false;
            while (!isSuccessful) {
                System.out.print("Username: ");
                String loginUser = input.nextLine();
                System.out.print("Password: ");
                String loginPass = input.nextLine();

                isSuccessful = auth.loginUser(loginUser, loginPass);
                System.out.println(auth.returnLoginStatus(isSuccessful, fName, lName));
            }
        }
    }
}

class Login {
    private String savedUser;
    private String savedPass;

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean isLongEnough = password.length() >= 8;
        boolean hasCapital = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>\\/?].*");
        return isLongEnough && hasCapital && hasNumber && hasSpecial;
    }

    public boolean checkCellPhoneNumber(String cell) {
        return cell.startsWith("+") && cell.length() <= 13;
    }

    public String registerUser(String username, String password, String cell) {        
        this.savedUser = username;
        this.savedPass = password;
        return "The two above conditions have been met, and the user has been registered successfully.";
    }

    public boolean loginUser(String username, String password) {
        return username.equals(savedUser) && password.equals(savedPass);
    }

    public String returnLoginStatus(boolean success, String fName, String lName) {
        if (success) {
            return "Welcome " + fName + ", " + lName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}