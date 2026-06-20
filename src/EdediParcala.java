public class EdediParcala {
    public static void main(String[] args) {

        int sayi = 583;

        int yuzler = sayi / 100;
        int onlar = (sayi % 100) / 10;
        int birler = sayi % 10;

        int cem = yuzler + onlar + birler;

        System.out.println("583 üçün:");
        System.out.println("Yüzlər: " + yuzler);
        System.out.println("Onlar: " + onlar);
        System.out.println("Birlər: " + birler);
        System.out.println("Cəm: " + cem);

        System.out.println("-------------------");

        int sayi2 = 907;

        int yuzler2 = sayi2 / 100;
        int onlar2 = (sayi2 % 100) / 10;
        int birler2 = sayi2 % 10;

        int cem2 = yuzler2 + onlar2 + birler2;

        System.out.println("907 üçün:");
        System.out.println("Yüzlər: " + yuzler2);
        System.out.println("Onlar: " + onlar2);
        System.out.println("Birlər: " + birler2);
        System.out.println("Cəm: " + cem2);
    }
}