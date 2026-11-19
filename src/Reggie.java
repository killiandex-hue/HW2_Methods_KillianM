import java.util.Scanner;

public class Reggie {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        String ssn = SafeInput.getRegExString(
                in, "Enter your SSN",
                "\\d{3}-\\d{2}-\\d{4}");


        String studentID = SafeInput.getRegExString(
                in, "Enter your UC Student M number",
                "(M|m)\\d{5}");


        String zipCode = SafeInput.getRegExString(
                in, "Enter your ZIP+4 code",
                "\\d{5}-\\d{4}");


        System.out.println("\nInformation entered:");
        System.out.println("SSN: " + ssn);
        System.out.println("Student M number: " + studentID);
        System.out.println("ZIP+4 code: " + zipCode);
    }
}