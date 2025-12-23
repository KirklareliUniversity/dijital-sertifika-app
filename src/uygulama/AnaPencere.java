package uygulama;
// Sınıfın uygulama paketine ait olduğunu belirtir.

import javax.swing.*;  
// Swing arayüz bileşenleri (JFrame, JButton, JTextArea vb.) için gerekli.

import java.awt.*;  
// Font, renkler ve grafik ayarları için kullanılır.

import java.awt.event.ActionListener;  
// Buton olaylarını dinlemek için gerekli (lambda ile kullanılıyor).

public class AnaPencere extends JFrame {
    // JFrame'i miras alan AnaPencere → uygulamanın ana penceresi olacak.

    private JTextField txtAd, txtKurs, txtTarih, txtKurum;
    // Kullanıcıdan sertifika verilerini almak için metin kutuları.

    private JTextArea txtKonsol;
    // İşlemlerin yazdırıldığı konsol alanı.

    private BlokZinciri blokZinciri = new BlokZinciri();
    // Blockchain yapısını tutan ana nesne.

    public AnaPencere() {
        // Ana pencere constructor → arayüz burada oluşturulur.

        setTitle("Dijital Sertifika Doğrulama Sistemi (Blockchain - SHA-256)");
        // Pencere başlığı.

        setSize(650, 500);
        // Pencere boyutu.

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        // Program pencere kapanınca tamamen kapansın.

        setLayout(null);
        // Absolute layout kullanıyoruz → bileşenleri elle konumlandırıyoruz.

        setLocationRelativeTo(null);
        // Pencere ekranın ortasında açılsın.

        // ---------- FORM ALANLARI ----------

        JLabel lblAd = new JLabel("Ad Soyad:");
        lblAd.setBounds(20, 20, 120, 25);
        add(lblAd);

        txtAd = new JTextField();
        txtAd.setBounds(140, 20, 200, 25);
        add(txtAd);

        JLabel lblKurs = new JLabel("Kurs / Sertifika:");
        lblKurs.setBounds(20, 60, 120, 25);
        add(lblKurs);

        txtKurs = new JTextField();
        txtKurs.setBounds(140, 60, 200, 25);
        add(txtKurs);

        JLabel lblTarih = new JLabel("Tarih:");
        lblTarih.setBounds(20, 100, 120, 25);
        add(lblTarih);

        txtTarih = new JTextField();
        txtTarih.setBounds(140, 100, 200, 25);
        add(txtTarih);

        JLabel lblKurum = new JLabel("Veren Kurum:");
        lblKurum.setBounds(20, 140, 120, 25);
        add(lblKurum);

        txtKurum = new JTextField();
        txtKurum.setBounds(140, 140, 200, 25);
        add(txtKurum);

        // ---------- BUTONLAR ----------

        JButton btnEkle = new JButton("Sertifika Ekle");
        btnEkle.setBounds(380, 20, 230, 35);
        add(btnEkle);

        JButton btnDogrula = new JButton("Sertifika Doğrula");
        btnDogrula.setBounds(380, 65, 230, 35);
        add(btnDogrula);

        JButton btnListe = new JButton("Blockchain'i Listele");
        btnListe.setBounds(380, 110, 230, 35);
        add(btnListe);

        // ---------- KONSOL ALANI ----------

        txtKonsol = new JTextArea();
        txtKonsol.setEditable(false);
        // Kullanıcı bu alanı değiştiremesin.

        txtKonsol.setFont(new Font("Monospaced", Font.PLAIN, 12));
        // Konsol çıktısı için daha düzgün görünüm.

        JScrollPane scroll = new JScrollPane(txtKonsol);
        // TextArea'ya kaydırma çubuğu ekler.

        scroll.setBounds(20, 190, 590, 260);
        add(scroll);

        // ---------- BUTON OLAYLARI ----------

        btnEkle.addActionListener(e -> sertifikaEkle());
        // Sertifika ekleme butonuna tıklanınca sertifikaEkle() çalışır.

        btnDogrula.addActionListener(e -> sertifikaDogrula());
        // Sertifika doğrulama butonu için.

        btnListe.addActionListener(e -> blockchainListele());
        // Blockchain zincirindeki blokları listeleyen fonksiyon.
    }

    // ------------------ SERTİFİKA EKLEME ------------------
    private void sertifikaEkle() {
        String ad = txtAd.getText().trim();
        String kurs = txtKurs.getText().trim();
        String tarih = txtTarih.getText().trim();
        String kurum = txtKurum.getText().trim();
        // Formdan girilen değerleri alır.

        if (ad.isEmpty() || kurs.isEmpty() || tarih.isEmpty() || kurum.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tüm alanları doldurmanız gerekiyor.",
                    "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }
        // Boş alan bırakılmışsa uyarı verir.

        Sertifika s = new Sertifika(ad, kurs, tarih, kurum);
        // Sertifika nesnesi oluşturulur.

        String veri = s.veriOlarakYaz();
        // Sertifikanın bütün verisi tek satır hâline çevrilir.

        String hash = Sha256Araci.sha256(veri);
        // Tek satırlık veri SHA-256 ile hash'lenir.

        blokZinciri.blokEkle(hash);
        // Hash blockchain'e yeni blok olarak eklenir.

        // Konsola bilgilendirme yazdırılır:
        txtKonsol.append(">>> YENİ SERTİFİKA EKLENDİ\n");
        txtKonsol.append("Veri: " + veri + "\n");
        txtKonsol.append("Hash: " + hash + "\n\n");
    }

    // ------------------ SERTİFİKA DOĞRULAMA ------------------
    private void sertifikaDogrula() {

        // Formdan veriler alınır:
        String ad = txtAd.getText().trim();
        String kurs = txtKurs.getText().trim();
        String tarih = txtTarih.getText().trim();
        String kurum = txtKurum.getText().trim();

        if (ad.isEmpty() || kurs.isEmpty() || tarih.isEmpty() || kurum.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Doğrulamak için tüm alanları doldurun.",
                    "Hata", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Sertifika s = new Sertifika(ad, kurs, tarih, kurum);
        String veri = s.veriOlarakYaz();
        String hash = Sha256Araci.sha256(veri);
        // Girilen bilgilerden hash yeniden hesaplanır.

        boolean varMi = blokZinciri.sertifikaVarMi(hash);
        // Hesaplanan hash blockchain’de var mı kontrol edilir.

        // Sonuç konsola yazdırılır:
        txtKonsol.append(">>> SERTİFİKA DOĞRULAMA\n");
        txtKonsol.append("Veri: " + veri + "\n");
        txtKonsol.append("Hesaplanan Hash: " + hash + "\n");
        txtKonsol.append(
                varMi
                ? "SONUÇ: SERTİFİKA GEÇERLİ\n\n"
                : "SONUÇ: KAYIT BULUNAMADI (GEÇERSİZ)\n\n"
        );
    }

    // ------------------ BLOCKCHAIN LİSTELEME ------------------
    private void blockchainListele() {
        txtKonsol.append("=== BLOK ZİNCİRİ ===\n");
        // Başlık eklenir.

        for (Blok b : blokZinciri.getZincir()) {
            // Her blok tek satır olarak yazdırılır.
            txtKonsol.append(
                    "Blok " + b.getIndex() +
                    " | Hash: " + b.getKendiHash() +
                    " | Önceki: " + b.getOncekiHash() + "\n"
            );
        }
        txtKonsol.append("\n");
    }

    // ------------------ ANA METOT ------------------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Arayüz güvenli şekilde başlatılır.
            AnaPencere p = new AnaPencere();
            p.setVisible(true);
        });
    }
}
