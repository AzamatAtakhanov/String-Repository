public class PasswordRules {
    public static void main(String[] args) {
        String password = "azabaza25";

        if (password.length() >= 8
            && checkUppercase(password)
            && checkLowercase(password)
            && checkDigits(password)
        )
        {
            System.out.println("Correct");
        }
        else{
            System.out.println("Wrong");
        }
    }
    public static boolean checkUppercase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if ('A' <= password.charAt(i) && password.charAt(i) <= 'Z') {
                return true;
            }
        }
        return false;
    }
    public static boolean checkLowercase(String password) {
        for (int i = 0; i < password.length(); i++) {
            if ('a' <= password.charAt(i) && password.charAt(i) <= 'z') {
                return true;
            }
        }
        return false;
    }
    public static boolean checkDigits(String password) {
        for (int i = 0; i < password.length(); i++) {
            if ('0' <= password.charAt(i) && password.charAt(i) <= '9') {
                return true;
            }
        }
        return false;
    }
}
