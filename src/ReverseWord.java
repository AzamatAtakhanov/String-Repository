public class ReverseWord {
    public static void main(String[] args) {
        String word = "Programming";

        for (int i = word.length() - 1; i >= 0 ; i--) {
            System.out.print(word.charAt(i));
        }
    }
}
