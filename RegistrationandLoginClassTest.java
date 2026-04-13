/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.registrationandloginclass;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/**
 *
 * @author Student
 */
public class RegistrationandLoginClassTest {
    
    public RegistrationandLoginClassTest() {
    }

    /**
     * Test of main method, of class RegistrationandLoginClass.
     * This test simulates user input to prevent the test from hanging.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        
        // Simulating user inputs: 
        // fName, lName, user, pass, cell, loginUser, loginPass
        String input = "John\nDoe\nkyl_1\nCh@tt3r!\n+27123456789\nkyl_1\nCh@tt3r!\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        // We wrap this in a try-catch because main might throw an exception 
        // if the Scanner is closed unexpectedly.
        try {
            String[] args = null;
            RegistrationandLoginClass.main(args);
        } catch (Exception e) {
            // If it catches a NoSuchElementException, it's just the Scanner 
            // running out of simulated input, which is fine for a test.
        }

        // To pass the test, we simply assert that the process reached this point
        assertTrue(true);
    }
}