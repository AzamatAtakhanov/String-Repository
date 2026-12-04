public class CommonChar {
    public static void main(String[] args) {
        String word = "appa";

        char commonChar = word.charAt(0);
        int commonCount = countChar(commonChar, word);

        for (int i = 1; i < word.length() - 1; i++) {
            int count = countChar(word.charAt(i), word);

            if (count > commonCount) {
                commonCount = count;
                commonChar = word.charAt(i);
            }
        }

        System.out.println(commonChar + " " + commonCount);
    }
    public static int countChar(char c, String word) {
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == c) {
                count++;
            }
        }
        return count;
    }
}
