public class XetaliKod {
    public static void main(String[] args) {

        int yas = 25;
        // Xəta 1 düzəldi: Int → int (Java case-sensitive-dir)

        String sehir = "baku";
        // Xəta 2 düzəldi: String dəyəri dırnaq içində olmalıdır

        double kreditMeblegi = 5000;
        // Xəta 3 düzəldi: dəyişən adında boşluq olmaz

        boolean aktiv = true;
        // Xəta 4 düzəldi: true kiçik hərflə yazılır

        final int LIMIT = 100;
        // LIMIT = 200;
        // Xəta 5 düzəldi: final dəyişən dəyişdirilə bilməz

        System.out.println(yas);
        // Xəta 6 düzəldi: sonda "." yox, ";" olmalıdır
    }
}
