import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First Name:");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name:");
        String lastName = sc.nextLine();

        System.out.println("Please enter the department from the following:");
        System.out.println("1. Technical");
        System.out.println("2. Admin");
        System.out.println("3. Human Resource");
        System.out.println("4. Legal");

        int choice = sc.nextInt();
        String department = "";

        switch (choice) {
            case 1: department = "Technical"; break;
            case 2: department = "Admin"; break;
            case 3: department = "HumanResource"; break;
            case 4: department = "Legal"; break;
            default: System.out.println("Invalid choice"); System.exit(0);
        }

        Employee employee = new Employee(firstName, lastName);
        CredentialService service = new CredentialService();

        String email = service.generateEmailAddress(employee.getFirstName(), employee.getLastName(), department);
        String password = service.generatePassword();

        service.showCredentials(employee, email, password);
    }
}
