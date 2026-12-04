public class CountVowel {
    public static void main(String[] args) {
        String text = "Apple";

        int count = 0;

        for (char c : text.toLowerCase().toCharArray()) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }

        System.out.println(count);
    }
}
