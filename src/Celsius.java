public class Celsius {
    public static void main(String[] args) {

        int c1 = 0;
        int c2 = 100;
        int c3 = 37;

        // int bölmə (səhv məntiq)
        double f1_invalid = c1 * 9 / 5 + 32;
        double f2_invalid = c2 * 9 / 5 + 32;
        double f3_invalid = c3 * 9 / 5 + 32;

        // double bölmə (düzgün məntiq)
        double f1_correct = c1 * 9.0 / 5 + 32;
        double f2_correct = c2 * 9.0 / 5 + 32;
        double f3_correct = c3 * 9.0 / 5 + 32;

        System.out.println("0°C int: " + f1_invalid + " | double: " + f1_correct);
        System.out.println("100°C int: " + f2_invalid + " | double: " + f2_correct);
        System.out.println("37°C int: " + f3_invalid + " | double: " + f3_correct);
    }
}