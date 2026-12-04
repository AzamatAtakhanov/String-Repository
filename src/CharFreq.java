public class CharFreq {
    public static void main(String[] args) {
        String word = "banana";
        String distinctChars = "";
        for (int j = 0; j < word.length(); j++) {
            char c = word.charAt(j);
            if (!distinctChars.contains(c + "")) {
                distinctChars += c;
                System.out.println(c + " : " + countChar(c, word));
            }
        }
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
