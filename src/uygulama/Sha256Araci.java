package uygulama;  
// Bu sınıfın 'uygulama' paketinde olduğunu belirtir.

import java.nio.charset.StandardCharsets;  
// String → byte dönüşümünde UTF-8 kullanmak için gerekli kütüphane.

import java.security.MessageDigest;  
// SHA-256 gibi kriptografik hash fonksiyonlarını sağlayan sınıf.

// SHA-256 hash hesaplama sınıfı
public class Sha256Araci {

    public static String sha256(String veri) {  
        // 'veri' parametresinin SHA-256 hash'ini döndüren static metod.
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");  
            // Java'nın içindeki SHA-256 algoritmasını çağırır.

            byte[] bytes = md.digest(veri.getBytes(StandardCharsets.UTF_8));  
            // Veriyi UTF-8 byte dizisine çevirip hash hesaplar.
            // Çıktı 32 byte'lık ham SHA-256 hash değeridir.

            StringBuilder sb = new StringBuilder();  
            // Hex formatına çevirmek için kullanılacak StringBuilder.

            for (byte b : bytes) {  
                // Her byte'ı döngüde işle.
                sb.append(String.format("%02x", b));  
                // Byte’ı 2 karakterlik hexadecimal stringe çevir.
                // Örnek: 15 → "0f"
            }

            return sb.toString();  
            // Tüm byte'lar hex'e çevrildi → final hash değeri döndürülür.

        } catch (Exception e) {  
            // Herhangi bir hata olursa çalışır (örn. algoritma bulunamazsa)
            throw new RuntimeException("SHA-256 hesaplanırken hata oluştu", e);  
            // Hata mesajı ile birlikte yeni bir RuntimeException fırlatır.
        }
    }
}
