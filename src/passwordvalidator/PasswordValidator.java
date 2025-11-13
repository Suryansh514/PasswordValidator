/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package passwordvalidator;

import java.util.Scanner;

/**
 *
 * @author surya
 */
public class PasswordValidator {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String password;
        boolean valid = false;

        // Loop until a valid password is entered
        do {
            System.out.print("Enter a password to validate: ");
            password = input.nextLine();

            valid = Validation.isValid(password);
            if (!valid) {
                System.out.println("Password is NOT valid! It must be at least 8 characters long, contain an uppercase letter, and include a special character.");
            }

        } while (!valid);

        System.out.println("Password is valid!");
        input.close();
    }

    private static boolean isValid(String password) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}

