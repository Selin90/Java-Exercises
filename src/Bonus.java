public class Bonus {
    public static void main(String[] args) {

        // Müştəri məlumatları
        String ad = "Leyla Hüseynova";
        int yas = 30;
        double ayligGelir = 1500.0;

        double kreditMebleg = 10000.0;
        int muddetAy = 12;
        double faiz = 15.0;
        boolean kreditTarixi = true;

        // Hesablamalar
        double umumiFaiz = kreditMebleg * faiz / 100;
        double umumiOdenis = kreditMebleg + umumiFaiz;
        double ayligOdenis = umumiOdenis / muddetAy;

        double gelirNisbeti = (ayligOdenis / ayligGelir) * 100;

        // Yoxlamalar
        boolean yasUygun = (yas >= 21 && yas <= 65);
        boolean gelirUygun = (ayligGelir > 800);
        boolean meblegUygun = (kreditMebleg >= 300 && kreditMebleg <= 50000);
        boolean nisbetUygun = (gelirNisbeti < 40);
        boolean tesdiq = yasUygun && gelirUygun && meblegUygun && nisbetUygun && kreditTarixi;

        // Çap
        System.out.println("Müştəri: " + ad);
        System.out.println("Yaş: " + yas);
        System.out.println("Aylıq gəlir: " + ayligGelir);

        System.out.println("Kredit məbləği: " + kreditMebleg);
        System.out.println("Müddət (ay): " + muddetAy);
        System.out.println("İllik faiz: " + faiz);

        System.out.println("Ümumi faiz: " + umumiFaiz);
        System.out.println("Ümumi ödəniş: " + umumiOdenis);
        System.out.println("Aylıq ödəniş: " + ayligOdenis);
        System.out.println("Gəlirə nisbət (%): " + gelirNisbeti);

        System.out.println("Yaş uyğundur? " + yasUygun);
        System.out.println("Gəlir uyğundur? " + gelirUygun);
        System.out.println("Məbləğ uyğundur? " + meblegUygun);
        System.out.println("Nisbət < 40%? " + nisbetUygun);
        System.out.println("Kredit tarixi var? " + kreditTarixi);

        System.out.println("Kredit təsdiqlənir? " + tesdiq);
    }
}
