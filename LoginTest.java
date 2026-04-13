package com.mycompany.registrationandloginclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Validated Test Class for Login
 * @author Student
 */
public class LoginTest {
    
    public LoginTest() {
    }

    /**
     * Test of checkUserName method
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        Login instance = new Login();
        
        // Test a correct username (has underscore, <= 5 chars)
        assertTrue(instance.checkUserName("kyl_1"));
        
        // Test an incorrect username (no underscore)
        assertFalse(instance.checkUserName("kyle1"));
        
        // Test an incorrect username (too long)
        assertFalse(instance.checkUserName("kyle_longname"));
    }

    /**
     * Test of checkPasswordComplexity method
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        Login instance = new Login();
        
        // Test a correct password
        assertTrue(instance.checkPasswordComplexity("Ch@tt3r!"));
        
        // Test an incorrect password (no capital)
        assertFalse(instance.checkPasswordComplexity("password123!"));
        
        // Test an incorrect password (no special char)
        assertFalse(instance.checkPasswordComplexity("Password123"));
    }

    /**
     * Test of checkCellPhoneNumber method
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        Login instance = new Login();
        
        // Correct South African number format
        assertTrue(instance.checkCellPhoneNumber("+27123456789"));
        
        // Incorrect (no +)
        assertFalse(instance.checkCellPhoneNumber("0712345678"));
    }

    /**
     * Test of registerUser method
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        Login instance = new Login();
        
        String expected = "The two above conditions have been met, and the user has been registered successfully.";
        String result = instance.registerUser("kyl_1", "Ch@tt3r!", "+27123456789");
        
        assertEquals(expected, result);
    }

    /**
     * Test of loginUser method
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        Login instance = new Login();
        
        // First register a user so we have something to log in to
        instance.registerUser("kyl_1", "Ch@tt3r!", "+27123456789");
        
        // Test successful login
        assertTrue(instance.loginUser("kyl_1", "Ch@tt3r!"));
        
        // Test failed login
        assertFalse(instance.loginUser("wrongUser", "wrongPass"));
    }

    /**
     * Test of returnLoginStatus method
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        Login instance = new Login();
        
        // Test successful message
        String expSuccess = "Welcome Kyle, Smith it is great to see you again.";
        String resSuccess = instance.returnLoginStatus(true, "Kyle", "Smith");
        assertEquals(expSuccess, resSuccess);
        
        // Test failure message
        String expFail = "Username or password incorrect, please try again.";
        String resFail = instance.returnLoginStatus(false, "Kyle", "Smith");
        assertEquals(expFail, resFail);
    }
}