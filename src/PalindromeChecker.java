public class PalindromeChecker {
    public static void main(String[] args) {
        String word = "appa";
        word = word.toLowerCase();
        boolean isPalindrome = true;

        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                isPalindrome = false;
            }
        }
        System.out.println("is palindrome: " + isPalindrome);
    }
}
