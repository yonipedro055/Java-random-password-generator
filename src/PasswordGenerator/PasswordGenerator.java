package PasswordGenerator;
import java.util.Scanner;
import java.security.SecureRandom;

public class PasswordGenerator {

	public static void main(String[] args) {
		System.out.println("Welcome to the password Generator.");
		System.out.println("Let's create a password!");
		
		Scanner input = new Scanner(System.in);
		
		// Asking user for password length.
		System.out.print("Enter password length: ");
		
		// checks if user's password length is valid.
		if (!input.hasNextInt()) {
			System.out.println("Please enter a whole number!");
			input.close();
			return;
		}
		int length = input.nextInt();
		
		if (length < 8 || length > 128) {
			System.out.println("Password length must be between 8 and 128.");
			input.close();
			return;
		}
		
		
		// prints password length.
		// method called that generates random password.
		System.out.println("Password length: " + length);
		
		String password  = generatePassword(length);
		
		System.out.println("Your generated password is: " + password);
		
		input.close();
	}
	
	// Method for generating random password.
	public static String generatePassword(int length) {

		String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
		String lowercase = "abcdefghijklmnopqrstuvwxyz";
		String numbers = "0123456789";
		String symbol = "!@#$%^&*";
		
		String allCharacters = uppercase + lowercase + numbers + symbol;
		
		SecureRandom random = new SecureRandom();
		
		String password = "";

		
		for (int i = 0; i < length; i++) {
			int randomIndex = random.nextInt(allCharacters.length());
			
			char randomCharacter = allCharacters.charAt(randomIndex);
			password = password + randomCharacter;
			
		}
		return password;
		
		
		
	}

}


