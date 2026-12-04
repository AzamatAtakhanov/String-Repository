public class UsernameChecker {
    public static void main(String[] args) {
        String username = "AzamatAtakhanov";

        if (username.length() > 5 && !username.contains(" ")) {
            System.out.println("Correct");
        }
        else{
            System.out.println("Wrong");
        }
    }
}
