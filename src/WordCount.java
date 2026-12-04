public class WordCount {
    public static void main(String[] args) {
        String text = "  I   love   Java    ";
        int count = 0;

        for (int i = 0; i < text.length() - 1; i++)
            if (text.charAt(i) != ' ' && (text.charAt(i + 1) == ' ' || i + 1 == text.length() - 1))
                count++;

        System.out.println(count);
    }
}
