public class Initials {
    public static void main(String[] args) {
        String name = "Azamat Atakhanov";

        String firstName = name.split(" ")[0];
        String lastName = name.split(" ")[1];

        System.out.println(firstName.charAt(0) + "." + lastName.charAt(0) + ".");
    }
}
