public class StringMetodlari {
    public static void main(String[] args) {

        String metn = " Salam, ABB Bank! ";

        // 1. Uzunluğu (trim-siz)
        System.out.println("Trim-siz uzunluq: " + metn.length());

        // 2. trim() sonra uzunluğu
        System.out.println("Trim sonra uzunluq: " + metn.trim().length());

        // 3. Böyük hərflə
        System.out.println("Böyük: " + metn.toUpperCase());

        // 4. Kiçik hərflə
        System.out.println("Kiçik: " + metn.toLowerCase());

        // 5. "ABB" var mi?
        System.out.println("ABB var? " + metn.contains("ABB"));

        // 6. "bank" var mi?
        System.out.println("bank var? " + metn.contains("bank"));

        // 7. "Bank"-ı "Kredit"-lə əvəz et
        System.out.println("Replace: " + metn.replace("Bank", "Kredit"));

        // 8. trim() sonra "Salam" ilə başlayır?
        System.out.println("Salam ilə başlayır? " + metn.trim().startsWith("Salam"));
    }
}