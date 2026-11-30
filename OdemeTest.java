abstract class OdemeIslemi {

    protected String musteriAdi;
    protected double tutar;
    public OdemeIslemi (String musteriAdi, double tutar) {
        this.musteriAdi = musteriAdi;
        this.tutar = tutar;
    }
    public void bilgiYazdir() {
        System.out.println("Musteri Adi: " + musteriAdi);
        System.out.println("odeme tutari " + tutar);
    }
    public abstract void odemeyiGerceklestir();
}
class KartOdeme extends OdemeIslemi{
    public String kartson4Hane;
    public KartOdeme(String musteriAdi,double tutar ,String kartson4Hane) {
        super(musteriAdi, tutar);
        this.kartson4Hane = kartson4Hane;
    }
    @Override
    public void odemeyiGerceklestir() {
        double komisyon= tutar *0.02;
        double toplamOdeme=tutar + komisyon;

        System.out.println("\n--- KART ÖDEME İŞLEMİ ---");
        bilgiYazdir();

        System.out.println("Kart Son 4 Hane: " + kartson4Hane);
        System.out.println("Komisyon (%2): " + komisyon + " TL");
        System.out.println("Toplam Ödeme: " + toplamOdeme + " TL");
    }
    public void taksitBilgisiYazdir(int taksitSayisi) {
        System.out.println(taksitSayisi + " taksit ile ödeme alınacaktır.");
    }
}
class CevrimiciOdeme extends OdemeIslemi{
    private String platformAdi;
    private boolean guvenliMi;

    public CevrimiciOdeme(String musteriAdi, double tutar, String platformAdi, boolean guvenliMi) {
        super(musteriAdi, tutar);
        this.platformAdi = platformAdi;
        this.guvenliMi = guvenliMi;
    }
    @Override
    public void odemeyiGerceklestir() {
        double komisyon = tutar * 0.015;   // %1.5
        double toplam = tutar + komisyon;

        System.out.print("Çevrim içi ödeme alındı -> ");
        System.out.print("Platform: " + platformAdi + ", ");
        System.out.print("Müşteri: " + musteriAdi + ", ");
        System.out.print("Tutar: " + tutar + ", ");
        System.out.print("Komisyon: " + komisyon + ", ");
        System.out.print("Toplam: " + toplam);

        if (guvenliMi) {
            System.out.print(" (Güvenli ödeme)");
        }
        System.out.println();
    }

    public void guvenlikBilgisiGoster() {
        if (guvenliMi) {
            System.out.println("Ek güvenlik aktif.");
        } else {
            System.out.println("Standart güvenlik kullanılıyor.");
        }
    }
}
public class OdemeTest {
    public static void main(String[] args) {

        // KartOdeme
        KartOdeme kart = new KartOdeme("Ayşe", 500, "1234");
        System.out.println("\n--- Kart Ödeme ---");
        kart.bilgiYazdir();
        kart.odemeyiGerceklestir();
        kart.taksitBilgisiYazdir(3);

        // CevrimiciOdeme
        CevrimiciOdeme online = new CevrimiciOdeme("Ayşe", 200, "PayFast", true);
        System.out.println("\n--- Çevrim İçi Ödeme ---");
        online.bilgiYazdir();
        online.odemeyiGerceklestir();
        online.guvenlikBilgisiGoster();

        System.out.println("\n--- Polimorfizm Upcasting ---");
        OdemeIslemi odemeRef = online;
        odemeRef.bilgiYazdir();
        odemeRef.odemeyiGerceklestir();

        System.out.println("\n--- Downcasting İşlemi ---");
        if (odemeRef instanceof CevrimiciOdeme) {
            CevrimiciOdeme cevir = (CevrimiciOdeme) odemeRef;
            cevir.guvenlikBilgisiGoster();
        }
    }
}