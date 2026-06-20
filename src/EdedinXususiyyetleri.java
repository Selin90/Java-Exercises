public class EdedinXususiyyetleri {
    public static void main(String[] args) {

        //n = 84
        int n = 84;

        boolean cut = (n % 2 == 0);
        boolean musbet = (n > 0);
        boolean ucBolunur = (n % 3 == 0);
        boolean yeddiBolunur = (n % 7 == 0);
        boolean ucVeYeddi = (n % 3 == 0) && (n % 7 == 0);
        boolean araliq = (n > 10 && n < 100);

        System.out.println("n = 84");
        System.out.println("Cüt: " + cut);
        System.out.println("Müsbət: " + musbet);
        System.out.println("3-ə bölünür: " + ucBolunur);
        System.out.println("7-yə bölünür: " + yeddiBolunur);
        System.out.println("3 və 7-yə bölünür: " + ucVeYeddi);
        System.out.println("10-dan böyük, 100-dən kiçik: " + araliq);

        System.out.println("------------------------");

        //n = 105
        n = 105;

        cut = (n % 2 == 0);
        musbet = (n > 0);
        ucBolunur = (n % 3 == 0);
        yeddiBolunur = (n % 7 == 0);
        ucVeYeddi = (n % 3 == 0) && (n % 7 == 0);
        araliq = (n > 10 && n < 100);

        System.out.println("n = 105");
        System.out.println("Cüt: " + cut);
        System.out.println("Müsbət: " + musbet);
        System.out.println("3-ə bölünür: " + ucBolunur);
        System.out.println("7-yə bölünür: " + yeddiBolunur);
        System.out.println("3 və 7-yə bölünür: " + ucVeYeddi);
        System.out.println("10-dan böyük, 100-dən kiçik: " + araliq);
    }
}
