public class AdSoyad {
    public static void main(String[] args) {

        String tamAd = "leyla hüseynova";

        // 1. Baş hərflər böyük (yalnız metodlarla)
        String duzgunAd =
                tamAd.substring(0,1).toUpperCase() +
                        tamAd.substring(1,6) +
                        tamAd.substring(6,7).toUpperCase() +
                        tamAd.substring(7);

        System.out.println("Baş hərflər böyük: " + duzgunAd);

        // 2. Ümumi uzunluğu
        System.out.println("Uzunluq: " + tamAd.length());

        // 3. İlk 5 hərf
        System.out.println("İlk 5 hərf: " + tamAd.substring(0, 5));

        // 4. Boşluq varmı?
        System.out.println("Boşluq var? " + tamAd.contains(" "));

        // 5. "leyla" ilə başlayırmı?
        System.out.println("Leyla ilə başlayır? " + tamAd.startsWith("leyla"));

        // 6. Böyük hərflə tam ad
        System.out.println("Böyük hərflə: " + tamAd.toUpperCase());
    }
}