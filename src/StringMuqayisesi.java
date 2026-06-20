public class StringMuqayisesi {
    public static void main(String[] args) {

        String s1 = "test";
        String s2 = "test";
        String s3 = "TEST";

        System.out.println(s1.equals(s2));
        // true -> eyni mətn

        System.out.println(s1.equals(s3));
        // false -> case-sensitive (test != TEST)

        System.out.println(s1.equalsIgnoreCase(s3));
        // true -> böyük/kiçik hərf fərqini ignore edir

        System.out.println(s1.equals("  test  ".trim()));
        // true -> trim() sonrası "test"

        // BONUS
        String s4 = new String("test");

        System.out.println(s1.equals(s4));
        // true -> məzmun eynidir
    }}