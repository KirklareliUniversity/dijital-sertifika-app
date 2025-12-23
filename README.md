# 🛡️ Dijital Sertifika Sorgulama Sistemi

## 📌 Proje Konusu

Bu proje, **blok zinciri (blockchain) mantığı** kullanılarak oluşturulan dijital sertifikaların güvenli bir şekilde saklanmasını, doğrulanmasını ve sorgulanmasını amaçlayan **Java tabanlı bir masaüstü uygulamasıdır**.

Sistem; SHA-256 hash algoritması ile sertifika bütünlüğünü garanti altına alır ve sertifikaların sonradan değiştirilmesini engeller. Kullanıcılar, kendilerine ait sertifikaları güvenli biçimde sorgulayabilir ve doğrulayabilir.

---

## 🎯 Projenin Amacı

* Dijital sertifikaların **sahteciliğe karşı korunması**
* Sertifika doğrulama işlemlerinin **hızlı ve güvenilir** şekilde yapılması
* Blok zinciri mantığının eğitim amaçlı uygulanması
* Nesne yönelimli programlama (OOP) prensiplerinin kullanılması

---

## ⚙️ Kurulum

### 🔧 Gereksinimler

* **JDK 8 veya üzeri**
* **IntelliJ IDEA** (Community veya Ultimate)
* **Java Swing** (JDK içerisinde hazır gelir)

> ❗ Bu projede harici bir veritabanı kullanılmamaktadır. Veriler bellek üzerinde blok zinciri yapısı ile saklanır.

---

## 💻 IntelliJ IDEA Proje Kurulumu

1. IntelliJ IDEA'yı açın.
2. **Dosya > Yeni > Mevcut Kaynaklardan Proje** yolunu izleyin.
3. Proje klasörünü seçip **Aç** butonuna tıklayın.
4. JDK sürümünün **8 veya üzeri** olduğundan emin olun.

---

## ▶️ Projeyi Çalıştırma

1. `AnaPencere.java` dosyasını bulun.
2. Dosya üzerinde sağ tıklayın.
3. **Çalıştır (Run 'AnaPencere.main()')** seçeneğine tıklayın.
4. Uygulama başlatıldığında grafik arayüz (GUI) açılacaktır.

---

## 🧩 Proje Yapısı

```
├── AnaPencere.java        # Kullanıcı arayüzü (Swing)
├── Blok.java              # Blok yapısını temsil eden sınıf
├── BlokZinciri.java       # Blockchain yönetimi
├── Sertifika.java         # Sertifika veri modeli
├── Sha256Araci.java       # SHA-256 hashleme aracı
```

---

## 🧠 Teknik Detaylar

### 🔐 Hashleme Mekanizması

* **SHA-256** algoritması kullanılmıştır
* Sertifika verileri hashlenerek bloklara eklenir
* Zincirdeki herhangi bir değişiklik bütün yapıyı bozar

### ⛓️ Blok Zinciri Yapısı

* Her blok bir önceki bloğun hash bilgisini tutar
* İlk blok (Genesis Block) özel olarak oluşturulur
* Sertifikalar zincire sıralı ve güvenli biçimde eklenir

---

## 🏗️ Mimari Yapı

### Katmanlı ve Nesne Yönelimli Yaklaşım

* **Model Katmanı**: `Sertifika`, `Blok`
* **İş Mantığı Katmanı**: `BlokZinciri`
* **Yardımcı Araçlar**: `Sha256Araci`
* **Sunum Katmanı (UI)**: `AnaPencere`

### OOP İlkeleri

* Kapsülleme (Encapsulation)
* Sorumlulukların ayrılması
* Modüler ve okunabilir kod yapısı

---

## 🔁 Değişkenler, Koşullar ve Döngüler

* Tüm sınıflarda değişkenler **private** olarak tanımlanmıştır
* Sertifika doğrulama işlemlerinde **if-else** koşulları kullanılmıştır
* Blok zinciri gezintilerinde **for döngüleri** aktif olarak kullanılmıştır

---

## ✨ Projenin Özellikleri

* Dijital sertifika oluşturma
* Sertifika hash doğrulama
* Blok zinciri üzerinde güvenli veri saklama
* Grafik kullanıcı arayüzü (Swing)
* Harici veritabanına ihtiyaç duymaz

---

## 🚀 Geliştirme Önerileri

* Verilerin dosya veya veritabanında kalıcı hale getirilmesi
* Web tabanlı sürüm (Spring Boot + React)
* QR kod ile sertifika doğrulama
* Kullanıcı rolleri (Admin / Kullanıcı)
* Zaman damgası (timestamp) geliştirmeleri

---

## ✅ Güçlü Yönler

* Blockchain mantığını sade ve anlaşılır şekilde uygular
* Güvenli hashleme sistemi
* Eğitim ve demo amaçlı kullanım için ideal
* Bağımsız ve taşınabilir yapı

---

## ❌ Zayıf Yönler

* Veriler uygulama kapatıldığında silinir
* Çok kullanıcılı yapı desteklenmez
* Gerçek dağıtık blockchain altyapısı içermez
* Swing arayüz modern değildir

---

## 📚 Bu Proje ile Neler Yapılabilir?

* Dijital sertifika doğrulama sistemi geliştirilebilir
* Eğitim kurumları için demo altyapı sunar
* Blockchain ve hashleme mantığı öğrenilebilir
* Akademik projelerde örnek olarak kullanılabilir

---

## 👨‍💻 Hazırlayanlar

* Yakup MASKAN (Grup Lideri)
* Mehmet Emin BAYSA 

---

📄 **Not:** Bu proje eğitim amaçlı geliştirilmiştir ve gerçek dünya blockchain sistemlerinin sadeleştirilmiş bir simülasyonudur.
