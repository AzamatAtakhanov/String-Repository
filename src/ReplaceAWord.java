public class ReplaceAWord {
    public static void main(String[] args) {
        String text = "Java java jvm java jdk";

        text = text.toLowerCase().replaceAll("java", "Programming");

        System.out.println(text);
    }
}
