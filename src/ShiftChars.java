public class ShiftChars {
    public static void main(String[] args) {
        String word = "JAVAZ";

        String encodedWord = "";
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == 'Z') {
                encodedWord += 'A';
            } else {
                encodedWord += (char) ((int) word.charAt(i) + 1);
            }
        }

        System.out.println(encodedWord);
    }
}
