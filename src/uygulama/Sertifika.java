package uygulama; // Bu sınıfın 'uygulama' paketinde olduğunu belirtir

public class Sertifika { // Sertifika bilgilerini tutan sınıf

    private String adSoyad; // Sertifika sahibinin adı soyadı
    private String kursAdi; // Alınan kurs ya da sertifika adı
    private String tarih; // Sertifika tarihi
    private String verenKurum; // Sertifikayı veren kurumun adı

    public Sertifika(String adSoyad, String kursAdi, String tarih, String verenKurum) { // Yapıcı metot
        this.adSoyad = adSoyad; // Ad soyadı ata
        this.kursAdi = kursAdi; // Kurs adını ata
        this.tarih = tarih; // Tarihi ata
        this.verenKurum = verenKurum; // Kurumu ata
    }

    // Hash için kullanılacak sabit formatlı metin
    public String veriOlarakYaz() { // Sertifika bilgilerini düz metin formatında döndürür
        return adSoyad + "|" + kursAdi + "|" + tarih + "|" + verenKurum; // Hash için kullanılacak format
    }

    @Override
    public String toString() { // Nesnenin yazı halini döndürür (debug amaçlı)
        return "Sertifika{" +
                "adSoyad='" + adSoyad + '\'' +
                ", kursAdi='" + kursAdi + '\'' +
                ", tarih='" + tarih + '\'' +
                ", verenKurum='" + verenKurum + '\'' +
                '}';
    }
}
