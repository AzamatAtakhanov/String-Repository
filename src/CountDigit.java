public class CountDigit {
    public static void main(String[] args) {
        String text = "Java2026!";

        int count = 0;
        for(char c : text.toCharArray()){
            if(c >= '0' && c <= '9'){
                count++;
            }
        }

        System.out.println(count);
    }
}
