package uygulama; // Bu sınıfın 'uygulama' paketinde olduğunu belirtir

import java.util.ArrayList; // ArrayList kullanımını içe aktarır
import java.util.List; // List arayüzünü içe aktarır

// Basit Blockchain yapısı
public class BlokZinciri { // Blok zincirini yöneten sınıf

    private List<Blok> zincir; // Blockchain içindeki blokları tutan liste

    public BlokZinciri() { // Yapıcı metot: zincir oluşturulduğunda çalışır
        this.zincir = new ArrayList<>(); // Yeni boş ArrayList oluştur
        // İlk blok (genesis)
        Blok genesis = new Blok(0, "GENESIS", "0"); // İlk blok: index 0, sertifika hash "GENESIS", önceki hash "0"
        zincir.add(genesis); // Genesis bloğunu zincire ekle
    }

    public void blokEkle(String sertifikaHash) { // Yeni bir blok ekleme fonksiyonu
        Blok son = zincir.get(zincir.size() - 1); // Zincirdeki son bloğu al
        Blok yeni = new Blok(zincir.size(), sertifikaHash, son.getKendiHash()); // Yeni blok: index = mevcut boyut, önceki hash = son bloğun hash'i
        zincir.add(yeni); // Yeni bloğu zincire ekle
    }

    // Sertifika hash'i zincirde var mı?
    public boolean sertifikaVarMi(String hash) { // Hash arama fonksiyonu
        for (Blok b : zincir) { // Zincirdeki tüm blokları dolaş
            if (b.getSertifikaHash().equals(hash)) { // Eğer sertifika hash'i eşleşirse
                return true; // Sertifika mevcut
            }
        }
        return false; // Eşleşen hash bulunamadı
    }

    public List<Blok> getZincir() { // Zincirin tamamını döndürür
        return zincir;
    }
}
