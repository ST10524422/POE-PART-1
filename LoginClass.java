/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.RegistrationandLoginClass;

/**
 *
 * @author Student
 */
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
        return "The user has been registered successfully.";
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