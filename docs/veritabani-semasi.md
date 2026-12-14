# Liman ve Balıkçılık Yönetim Sistemi: Veritabanı Şeması (Taslak v1, 24 tablo)

Use-case diyagramından türetildi. İsimler Türkçe, `snake_case`, Türkçe karakter yok (Spring/JPA ile sorun çıkmasın diye).
Her tablonun birincil anahtarı `id` (otomatik artan). `*` = zorunlu (NOT NULL), `FK` = yabancı anahtar.

## 1. Diyagramda olmayan, eklenmesini önerdiğim tablolar

| Tablo | Neden gerekli |
|---|---|
| `kullanicilar` | Giriş (login) ve rol: Kaptan, Tekne sahibi, Liman denetçisi, Hal görevlisi, Admin |
| `tekneler` | Sefer, bakım, yakıt, belge, ruhsat, denetim hepsi bir tekneye bağlı |
| `tekne_sahipleri` | Tekne sahibi kaptan olmayabilir (diyagramda belirtilmiş) |
| `limanlar` | Seferin çıkış/dönüş limanı, denetimin yapıldığı liman, teknenin bağlı olduğu liman |
| `sefer_murettebat` | Hangi çalışan hangi sefere çıktı (çoka çok ilişki) |
| `belge_turleri` | Belge türleri sabit bir liste (sigorta, sağlık raporu, telsiz belgesi...) |
| `denetim_belge_kontrolleri` | Denetimde hangi belgeye bakıldı, sonucu ne (diyagramdaki «include») |
| `satis_kalemleri` | Bir hal satışında birden fazla balık türü olabilir |

## 2. Tablolar

### Kullanıcı ve personel
**unvanlar**: id, ad* (Kaptan, Tayfa, Makinist, Aşçı...)

**kullanicilar**: id, kullanici_adi* (UNIQUE), sifre_hash*, rol* (KAPTAN / TEKNE_SAHIBI / DENETCI / HAL_GOREVLISI / ADMIN), ad*, soyad*, telefon, aktif_mi*

**calisanlar**: id, ad*, soyad*, tc_kimlik_no* (UNIQUE), telefon, dogum_tarihi, ise_giris_tarihi, unvan_id* FK→unvanlar, tekne_id FK→tekneler, kullanici_id FK→kullanicilar (UNIQUE, boş olabilir: sadece kaptanın hesabı olur)

### Tekne ve liman
**limanlar**: id, ad*, il*, ilce

**tekne_sahipleri**: id, ad_soyad_veya_firma*, tc_veya_vergi_no* (UNIQUE), telefon, adres, kullanici_id FK→kullanicilar (UNIQUE, boş olabilir)

**tekneler**: id, ad*, baglama_kutuk_no* (UNIQUE), tekne_tipi (gırgır, trol, uzatma...), boy_m, motor_gucu_hp, yapim_yili, sahip_id* FK→tekne_sahipleri, bagli_liman_id* FK→limanlar

### Sefer ve kayıtlar (Kaptan)
**seferler**: id, tekne_id* FK, kaptan_id* FK→calisanlar, cikis_liman_id* FK→limanlar, donus_liman_id FK→limanlar, cikis_zamani*, donus_zamani, durum* (PLANLANDI / DENIZDE / TAMAMLANDI / IPTAL)
  - Kontrol: donus_zamani > cikis_zamani

**sefer_murettebat**: sefer_id FK, calisan_id FK → birleşik PK (sefer_id, calisan_id)

**hava_durumu_raporlari**: id, sefer_id* FK, rapor_zamani*, ruzgar_hizi_knot, dalga_yuksekligi_m, sicaklik_c, gorus_mesafesi_km, uygunluk* (UYGUN / RISKLI / UYGUN_DEGIL), kaynak (ör. MGM)

**balik_turleri**: id, ad* (UNIQUE), latince_ad, min_av_boyu_cm, av_yasagi_baslangic, av_yasagi_bitis

**av_kayitlari**: id, sefer_id* FK, balik_turu_id* FK, miktar_kg* (>0), av_bolgesi, av_zamani

**bakim_kayitlari**: id, tekne_id* FK, bakim_tarihi*, bakim_turu* (motor, gövde, elektrik...), aciklama, maliyet, yapan_firma, giren_kullanici_id FK→kullanicilar

**yakit_ikmal_kayitlari**: id, tekne_id* FK, sefer_id FK (boş olabilir), liman_id FK, ikmal_tarihi*, yakit_turu* (MAZOT / BENZIN), miktar_litre* (>0), birim_fiyat

### Liman denetimi (Liman denetçisi)
**belge_turleri**: id, ad* (UNIQUE), zorunlu_mu*

**belgeler**: id, tekne_id* FK, belge_turu_id* FK, belge_no*, verilis_tarihi*, gecerlilik_bitis_tarihi

**ruhsatlar**: id, tekne_id* FK, ruhsat_no* (UNIQUE), ruhsat_turu*, verilis_tarihi*, bitis_tarihi*, durum* (AKTIF / ASKIDA / IPTAL)

**liman_denetimleri**: id, tekne_id* FK, denetci_id* FK→kullanicilar, liman_id* FK, denetim_zamani*, ruhsat_id FK→ruhsatlar, ruhsat_gecerli_mi, sonuc* (UYGUN / EKSIK_VAR / CEZALI), notlar

**denetim_belge_kontrolleri**: denetim_id FK, belge_turu_id FK → birleşik PK; belge_id FK (bulunduysa), durum* (GECERLI / SURESI_DOLMUS / YOK)

**ceza_turleri**: id, ad* (UNIQUE), aciklama, varsayilan_tutar*

**cezalar**: id, denetim_id* FK, ceza_turu_id* FK, tutar*, aciklama, son_odeme_tarihi, odeme_durumu* (ODENMEDI / ODENDI / ITIRAZ)
  - «extend» ilişkisi: ceza her zaman bir denetime bağlı.

### Hal satışı ve sevkiyat (Hal görevlisi)
**musteriler**: id, ad_unvan*, vergi_no (UNIQUE), telefon, adres

**hal_satislari**: id, musteri_id* FK, hal_gorevlisi_id* FK→kullanicilar, satis_zamani*
  - Toplam tutar saklanmaz; satış kalemlerinden hesaplanır (3NF).

**satis_kalemleri**: id, satis_id* FK, av_kaydi_id* FK→av_kayitlari, miktar_kg* (>0), birim_fiyat* (>0)
  - Balık türü av kaydından gelir, tekrar yazılmaz. Böylece "bu balık hangi tekneden, hangi seferden" izlenebilir.

**sevkiyatlar**: id, satis_id* FK, arac_plaka*, sofor_adi, varis_adresi*, cikis_zamani, tahmini_varis, teslim_zamani, durum* (HAZIRLANIYOR / YOLDA / TESLIM_EDILDI / IPTAL)

## 3. İlişki özeti

```mermaid
erDiagram
  tekne_sahipleri ||--o{ tekneler : sahibi
  limanlar ||--o{ tekneler : bagli
  unvanlar ||--o{ calisanlar : unvan
  tekneler ||--o{ calisanlar : calisir
  kullanicilar |o--o| calisanlar : hesap
  tekneler ||--o{ seferler : yapar
  calisanlar ||--o{ seferler : kaptan
  seferler ||--o{ sefer_murettebat : ""
  calisanlar ||--o{ sefer_murettebat : ""
  seferler ||--o{ hava_durumu_raporlari : kontrol
  seferler ||--o{ av_kayitlari : av
  balik_turleri ||--o{ av_kayitlari : tur
  tekneler ||--o{ bakim_kayitlari : bakim
  tekneler ||--o{ yakit_ikmal_kayitlari : yakit
  tekneler ||--o{ belgeler : belge
  belge_turleri ||--o{ belgeler : tur
  tekneler ||--o{ ruhsatlar : ruhsat
  tekneler ||--o{ liman_denetimleri : denetlenir
  kullanicilar ||--o{ liman_denetimleri : denetci
  liman_denetimleri ||--o{ denetim_belge_kontrolleri : kontrol
  liman_denetimleri ||--o{ cezalar : ceza
  ceza_turleri ||--o{ cezalar : tur
  musteriler ||--o{ hal_satislari : alir
  hal_satislari ||--|{ satis_kalemleri : kalem
  av_kayitlari ||--o{ satis_kalemleri : kaynak
  hal_satislari ||--o{ sevkiyatlar : sevk
```

## 4. Açık sorular
1. Veritabanı motoru: PostgreSQL (önerim) mi, MySQL mi?
2. Belgeler sadece tekneye mi ait, yoksa çalışanların belgeleri de (kaptan ehliyeti, sağlık raporu) takip edilecek mi?
3. Bir tekne sahibinin birden çok teknesi olabilir; bir çalışan sabit bir teknede mi çalışır, yoksa her sefer farklı tekneye çıkabilir mi? (Şu an: sabit tekne + sefer bazında mürettebat listesi)
