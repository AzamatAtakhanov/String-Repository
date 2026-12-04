public class UniversityEmailChecker {
    public static void main(String[] args) {
        String email = "alatoo@university.edu";

        if (email.endsWith("@university.edu")) {
            System.out.println("Correct");
        }
        else {
            System.out.println("Wrong");
        }
    }
}
