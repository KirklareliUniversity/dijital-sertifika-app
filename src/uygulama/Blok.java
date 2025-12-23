package uygulama; // Bu sınıfın 'uygulama' paketinde olduğunu belirtir

// Blockchain içindeki tek bir blok
public class Blok { // Blok sınıfı: her blok bir sertifika hash'ini taşır

    private int index; // Bloğun sırasını tutan numara
    private long zamanDamgasi; // Bloğun oluşturulduğu zamanı milisaniye olarak tutar
    private String sertifikaHash; // Sertifikadan üretilen SHA-256 hash değeri
    private String oncekiHash; // Bir önceki bloğun hash değeri
    private String kendiHash; // Bu bloğun kendi hash değeri

    public Blok(int index, String sertifikaHash, String oncekiHash) { // Blok oluşturucusu
        this.index = index; // Blok numarasını ata
        this.zamanDamgasi = System.currentTimeMillis(); // Oluşturulma zamanını kaydet
        this.sertifikaHash = sertifikaHash; // Sertifika hash'ini kaydet
        this.oncekiHash = oncekiHash; // Bir önceki bloğun hash'ini kaydet
        this.kendiHash = hashHesapla(); // Bu bloğun hash'ini hesaplayıp kaydet
    }

    // Bu bloğa ait hash'i hesapla
    public String hashHesapla() { // Bloğun hash hesaplama fonksiyonu
        String veri = index + "|" + zamanDamgasi + "|" + sertifikaHash + "|" + oncekiHash; // Hashlenecek veri
        return Sha256Araci.sha256(veri); // SHA-256 ile verinin hash'ini döndür
    }

    public int getIndex() { // Bloğun index numarasını dışarı verir
        return index;
    }

    public String getSertifikaHash() { // Sertifika hash'ini döndürür
        return sertifikaHash;
    }

    public String getOncekiHash() { // Önceki blok hash'ini döndürür
        return oncekiHash;
    }

    public String getKendiHash() { // Bu bloğa ait hash'i döndürür
        return kendiHash;
    }

    @Override
    public String toString() { // Nesnenin metin hali: debug için kullanışlıdır
        return "Blok{" +
                "index=" + index +
                ", zamanDamgasi=" + zamanDamgasi +
                ", sertifikaHash='" + sertifikaHash + '\'' +
                ", oncekiHash='" + oncekiHash + '\'' +
                ", kendiHash='" + kendiHash + '\'' +
                '}';
    }
}
