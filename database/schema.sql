-- Liman ve Balıkçılık Yönetim Sistemi - PostgreSQL şeması
-- Çalıştırma: psql -d <veritabani_adi> -f database/schema.sql

-- ===================== Kullanıcı ve personel =====================
CREATE TABLE unvanlar (
    id  SERIAL PRIMARY KEY,
    ad  VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE kullanicilar (
    id             SERIAL PRIMARY KEY,
    kullanici_adi  VARCHAR(50)  NOT NULL UNIQUE,
    sifre_hash     VARCHAR(255) NOT NULL,
    ad             VARCHAR(50)  NOT NULL,
    soyad          VARCHAR(50)  NOT NULL,
    telefon        VARCHAR(20),
    aktif_mi       BOOLEAN      NOT NULL DEFAULT TRUE
);

-- Bir kullanıcının birden fazla rolü olabilir (ör. hem KAPTAN hem TEKNE_SAHIBI)
CREATE TABLE kullanici_rolleri (
    kullanici_id  INT NOT NULL REFERENCES kullanicilar(id) ON DELETE CASCADE,
    rol           VARCHAR(20) NOT NULL
                  CHECK (rol IN ('KAPTAN','TEKNE_SAHIBI','DENETCI','HAL_GOREVLISI','ADMIN')),
    PRIMARY KEY (kullanici_id, rol)
);

-- ===================== Tekne ve liman =====================
CREATE TABLE limanlar (
    id    SERIAL PRIMARY KEY,
    ad    VARCHAR(100) NOT NULL,
    il    VARCHAR(50)  NOT NULL,
    ilce  VARCHAR(50),
    UNIQUE (ad, il)
);

CREATE TABLE tekne_sahipleri (
    id                    SERIAL PRIMARY KEY,
    ad_soyad_veya_firma   VARCHAR(150) NOT NULL,
    tc_veya_vergi_no      VARCHAR(11)  NOT NULL UNIQUE,
    telefon               VARCHAR(20),
    adres                 TEXT,
    kullanici_id          INT UNIQUE REFERENCES kullanicilar(id)
);

CREATE TABLE tekneler (
    id                SERIAL PRIMARY KEY,
    ad                VARCHAR(100) NOT NULL,
    baglama_kutuk_no  VARCHAR(30)  NOT NULL UNIQUE,
    tekne_tipi        VARCHAR(30),
    boy_m             NUMERIC(5,2) CHECK (boy_m > 0),
    motor_gucu_hp     INT          CHECK (motor_gucu_hp > 0),
    yapim_yili        SMALLINT     CHECK (yapim_yili BETWEEN 1900 AND 2100),
    sahip_id          INT NOT NULL REFERENCES tekne_sahipleri(id),
    bagli_liman_id    INT NOT NULL REFERENCES limanlar(id)
);

CREATE TABLE calisanlar (
    id                SERIAL PRIMARY KEY,
    ad                VARCHAR(50) NOT NULL,
    soyad             VARCHAR(50) NOT NULL,
    tc_kimlik_no      CHAR(11)    NOT NULL UNIQUE,
    telefon           VARCHAR(20),
    dogum_tarihi      DATE,
    ise_giris_tarihi  DATE,
    unvan_id          INT NOT NULL REFERENCES unvanlar(id),
    kullanici_id      INT UNIQUE REFERENCES kullanicilar(id),
    aktif_mi          BOOLEAN NOT NULL DEFAULT TRUE
);

-- Çalışanın hangi teknede çalıştığı. bitis_tarihi boş olan kayıt = şu anki teknesi.
-- Tekne değiştirirse eski kayda bitis_tarihi yazılır, yeni kayıt eklenir (geçmiş korunur).
CREATE TABLE calisan_tekne_atamalari (
    id                 SERIAL PRIMARY KEY,
    calisan_id         INT  NOT NULL REFERENCES calisanlar(id),
    tekne_id           INT  NOT NULL REFERENCES tekneler(id),
    baslangic_tarihi   DATE NOT NULL,
    bitis_tarihi       DATE,
    CHECK (bitis_tarihi IS NULL OR bitis_tarihi >= baslangic_tarihi)
);
-- Bir çalışanın aynı anda tek bir aktif teknesi olabilir
CREATE UNIQUE INDEX uq_calisan_aktif_tekne
    ON calisan_tekne_atamalari(calisan_id) WHERE bitis_tarihi IS NULL;

-- ===================== Sefer ve kayıtlar (Kaptan) =====================
CREATE TABLE seferler (
    id              SERIAL PRIMARY KEY,
    tekne_id        INT NOT NULL REFERENCES tekneler(id),
    kaptan_id       INT NOT NULL REFERENCES calisanlar(id),
    cikis_liman_id  INT NOT NULL REFERENCES limanlar(id),
    donus_liman_id  INT REFERENCES limanlar(id),
    cikis_zamani    TIMESTAMP NOT NULL,
    donus_zamani    TIMESTAMP,
    durum           VARCHAR(15) NOT NULL DEFAULT 'PLANLANDI'
                    CHECK (durum IN ('PLANLANDI','DENIZDE','TAMAMLANDI','IPTAL')),
    CHECK (donus_zamani IS NULL OR donus_zamani > cikis_zamani)
);

CREATE TABLE hava_durumu_raporlari (
    id                  SERIAL PRIMARY KEY,
    sefer_id            INT NOT NULL REFERENCES seferler(id) ON DELETE CASCADE,
    rapor_zamani        TIMESTAMP NOT NULL,
    ruzgar_hizi_knot    NUMERIC(5,1) CHECK (ruzgar_hizi_knot >= 0),
    dalga_yuksekligi_m  NUMERIC(4,1) CHECK (dalga_yuksekligi_m >= 0),
    sicaklik_c          NUMERIC(4,1),
    gorus_mesafesi_km   NUMERIC(5,1) CHECK (gorus_mesafesi_km >= 0),
    uygunluk            VARCHAR(15) NOT NULL
                        CHECK (uygunluk IN ('UYGUN','RISKLI','UYGUN_DEGIL')),
    kaynak              VARCHAR(50)
);

CREATE TABLE balik_turleri (
    id                   SERIAL PRIMARY KEY,
    ad                   VARCHAR(50) NOT NULL UNIQUE,
    latince_ad           VARCHAR(100),
    min_av_boyu_cm       NUMERIC(5,1) CHECK (min_av_boyu_cm > 0),
    av_yasagi_baslangic  DATE,
    av_yasagi_bitis      DATE
);

CREATE TABLE av_kayitlari (
    id             SERIAL PRIMARY KEY,
    sefer_id       INT NOT NULL REFERENCES seferler(id),
    balik_turu_id  INT NOT NULL REFERENCES balik_turleri(id),
    miktar_kg      NUMERIC(10,2) NOT NULL CHECK (miktar_kg > 0),
    av_bolgesi     VARCHAR(100),
    av_zamani      TIMESTAMP
);

CREATE TABLE bakim_kayitlari (
    id                  SERIAL PRIMARY KEY,
    tekne_id            INT NOT NULL REFERENCES tekneler(id),
    bakim_tarihi        DATE NOT NULL,
    bakim_turu          VARCHAR(50) NOT NULL,
    aciklama            TEXT,
    maliyet             NUMERIC(12,2) CHECK (maliyet >= 0),
    yapan_firma         VARCHAR(100),
    giren_kullanici_id  INT REFERENCES kullanicilar(id)
);

CREATE TABLE yakit_ikmal_kayitlari (
    id            SERIAL PRIMARY KEY,
    tekne_id      INT NOT NULL REFERENCES tekneler(id),
    sefer_id      INT REFERENCES seferler(id),
    liman_id      INT REFERENCES limanlar(id),
    ikmal_tarihi  TIMESTAMP NOT NULL,
    yakit_turu    VARCHAR(10) NOT NULL CHECK (yakit_turu IN ('MAZOT','BENZIN')),
    miktar_litre  NUMERIC(10,2) NOT NULL CHECK (miktar_litre > 0),
    birim_fiyat   NUMERIC(10,2) CHECK (birim_fiyat >= 0)
);

-- ===================== Liman denetimi (Liman denetçisi) =====================
CREATE TABLE belge_turleri (
    id         SERIAL PRIMARY KEY,
    ad         VARCHAR(100) NOT NULL UNIQUE,
    zorunlu_mu BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE belgeler (
    id                       SERIAL PRIMARY KEY,
    tekne_id                 INT NOT NULL REFERENCES tekneler(id),
    belge_turu_id            INT NOT NULL REFERENCES belge_turleri(id),
    belge_no                 VARCHAR(50) NOT NULL,
    verilis_tarihi           DATE NOT NULL,
    gecerlilik_bitis_tarihi  DATE,
    UNIQUE (belge_turu_id, belge_no),
    CHECK (gecerlilik_bitis_tarihi IS NULL OR gecerlilik_bitis_tarihi >= verilis_tarihi)
);

CREATE TABLE ruhsatlar (
    id              SERIAL PRIMARY KEY,
    tekne_id        INT NOT NULL REFERENCES tekneler(id),
    ruhsat_no       VARCHAR(50) NOT NULL UNIQUE,
    ruhsat_turu     VARCHAR(50) NOT NULL,
    verilis_tarihi  DATE NOT NULL,
    bitis_tarihi    DATE NOT NULL,
    durum           VARCHAR(10) NOT NULL DEFAULT 'AKTIF'
                    CHECK (durum IN ('AKTIF','ASKIDA','IPTAL')),
    CHECK (bitis_tarihi >= verilis_tarihi)
);

CREATE TABLE liman_denetimleri (
    id                SERIAL PRIMARY KEY,
    tekne_id          INT NOT NULL REFERENCES tekneler(id),
    denetci_id        INT NOT NULL REFERENCES kullanicilar(id),
    liman_id          INT NOT NULL REFERENCES limanlar(id),
    denetim_zamani    TIMESTAMP NOT NULL,
    ruhsat_id         INT REFERENCES ruhsatlar(id),
    ruhsat_gecerli_mi BOOLEAN,
    sonuc             VARCHAR(10) NOT NULL
                      CHECK (sonuc IN ('UYGUN','EKSIK_VAR','CEZALI')),
    notlar            TEXT
);

CREATE TABLE denetim_belge_kontrolleri (
    denetim_id     INT NOT NULL REFERENCES liman_denetimleri(id) ON DELETE CASCADE,
    belge_turu_id  INT NOT NULL REFERENCES belge_turleri(id),
    belge_id       INT REFERENCES belgeler(id),
    durum          VARCHAR(15) NOT NULL
                   CHECK (durum IN ('GECERLI','SURESI_DOLMUS','YOK')),
    PRIMARY KEY (denetim_id, belge_turu_id)
);

CREATE TABLE ceza_turleri (
    id                SERIAL PRIMARY KEY,
    ad                VARCHAR(100) NOT NULL UNIQUE,
    aciklama          TEXT,
    varsayilan_tutar  NUMERIC(12,2) NOT NULL CHECK (varsayilan_tutar >= 0)
);

CREATE TABLE cezalar (
    id                SERIAL PRIMARY KEY,
    denetim_id        INT NOT NULL REFERENCES liman_denetimleri(id),
    ceza_turu_id      INT NOT NULL REFERENCES ceza_turleri(id),
    tutar             NUMERIC(12,2) NOT NULL CHECK (tutar >= 0),
    aciklama          TEXT,
    son_odeme_tarihi  DATE,
    odeme_durumu      VARCHAR(10) NOT NULL DEFAULT 'ODENMEDI'
                      CHECK (odeme_durumu IN ('ODENMEDI','ODENDI','ITIRAZ'))
);

-- ===================== Sevkiyat ve hal satışı (Hal görevlisi) =====================
CREATE TABLE haller (
    id     SERIAL PRIMARY KEY,
    ad     VARCHAR(100) NOT NULL,
    il     VARCHAR(50)  NOT NULL,
    adres  TEXT,
    UNIQUE (ad, il)
);

-- Limandan hale yapılan taşıma
CREATE TABLE sevkiyatlar (
    id                  SERIAL PRIMARY KEY,
    cikis_liman_id      INT NOT NULL REFERENCES limanlar(id),
    varis_hal_id        INT NOT NULL REFERENCES haller(id),
    arac_plaka          VARCHAR(15) NOT NULL,
    sofor_adi           VARCHAR(100),
    cikis_zamani        TIMESTAMP,
    tahmini_varis       TIMESTAMP,
    varis_zamani        TIMESTAMP,
    durum               VARCHAR(15) NOT NULL DEFAULT 'HAZIRLANIYOR'
                        CHECK (durum IN ('HAZIRLANIYOR','YOLDA','HALE_ULASTI','IPTAL')),
    kaydeden_kullanici_id INT REFERENCES kullanicilar(id),
    CHECK (varis_zamani IS NULL OR cikis_zamani IS NULL OR varis_zamani >= cikis_zamani)
);

-- Sevkiyatla hangi avdan ne kadar balık taşındı
CREATE TABLE sevkiyat_kalemleri (
    sevkiyat_id  INT NOT NULL REFERENCES sevkiyatlar(id) ON DELETE CASCADE,
    av_kaydi_id  INT NOT NULL REFERENCES av_kayitlari(id),
    miktar_kg    NUMERIC(10,2) NOT NULL CHECK (miktar_kg > 0),
    PRIMARY KEY (sevkiyat_id, av_kaydi_id)
);

CREATE TABLE musteriler (
    id         SERIAL PRIMARY KEY,
    ad_unvan   VARCHAR(150) NOT NULL,
    vergi_no   VARCHAR(11) UNIQUE,
    telefon    VARCHAR(20),
    adres      TEXT
);

CREATE TABLE hal_satislari (
    id                SERIAL PRIMARY KEY,
    hal_id            INT NOT NULL REFERENCES haller(id),
    musteri_id        INT NOT NULL REFERENCES musteriler(id),
    hal_gorevlisi_id  INT NOT NULL REFERENCES kullanicilar(id),
    satis_zamani      TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE satis_kalemleri (
    id           SERIAL PRIMARY KEY,
    satis_id     INT NOT NULL REFERENCES hal_satislari(id) ON DELETE CASCADE,
    av_kaydi_id  INT NOT NULL REFERENCES av_kayitlari(id),
    miktar_kg    NUMERIC(10,2) NOT NULL CHECK (miktar_kg > 0),
    birim_fiyat  NUMERIC(10,2) NOT NULL CHECK (birim_fiyat > 0)
);

-- ===================== Sık kullanılan sorgular için indeksler =====================
CREATE INDEX idx_seferler_tekne          ON seferler(tekne_id);
CREATE INDEX idx_av_kayitlari_sefer      ON av_kayitlari(sefer_id);
CREATE INDEX idx_bakim_tekne             ON bakim_kayitlari(tekne_id);
CREATE INDEX idx_yakit_tekne             ON yakit_ikmal_kayitlari(tekne_id);
CREATE INDEX idx_belgeler_tekne          ON belgeler(tekne_id);
CREATE INDEX idx_denetimler_tekne        ON liman_denetimleri(tekne_id);
CREATE INDEX idx_satis_kalemleri_satis   ON satis_kalemleri(satis_id);
CREATE INDEX idx_sevkiyatlar_hal         ON sevkiyatlar(varis_hal_id);
