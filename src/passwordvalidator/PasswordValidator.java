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

        System.out.print("Enter a password to validate: ");
        String password = input.nextLine();

        boolean valid = PasswordValidator.isValid(password);

        if (valid) {
            System.out.println("Password is valid!");
        } else {
            System.out.println("Password is NOT valid!");
        }

        input.close();
    }
    }

