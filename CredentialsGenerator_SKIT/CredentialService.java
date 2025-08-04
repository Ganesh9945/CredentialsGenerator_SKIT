import java.util.Random;

public class CredentialService {

    public String generateEmailAddress(String firstName, String lastName, String department) {
        return firstName.toLowerCase() + lastName.toLowerCase() + "@" + department.toLowerCase() + ".skit.ac.in";
    }

    public String generatePassword() {
        String capitalLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String smallLetters = "abcdefghijklmnopqrstuvwxyz";
        String numbers = "0123456789";
        String specialChars = "!@#$%^&*()-_";

        String combined = capitalLetters + smallLetters + numbers + specialChars;
        Random random = new Random();
        StringBuilder password = new StringBuilder();

        password.append(capitalLetters.charAt(random.nextInt(capitalLetters.length())));
        password.append(smallLetters.charAt(random.nextInt(smallLetters.length())));
        password.append(numbers.charAt(random.nextInt(numbers.length())));
        password.append(specialChars.charAt(random.nextInt(specialChars.length())));

        for (int i = 4; i < 10; i++) {
            password.append(combined.charAt(random.nextInt(combined.length())));
        }

        return password.toString();
    }

    public void showCredentials(Employee employee, String email, String password) {
        System.out.println("Dear " + employee.getFirstName() + ", your generated credentials are as follows:");
        System.out.println("Email    --> " + email);
        System.out.println("Password --> " + password);
    }
}
