# Blok Vurgulama — Minecraft 1.21.11 Fabric

PvP kaçışında yakındaki yerleştirilebilir blok konumlarını renkli çizgilerle gösteren istemci tarafı mod.

## Özellikler
- Ayak altı / aşağıdaki uygun konumlar: yeşil
- Ön taraftaki uygun konumlar: mavi
- Yan ve diğer yönler: turuncu / mor
- Yakın çevrede 5×5 yatay ve 3 katmanlık tarama
- `H` tuşuyla aç/kapat
- Sunucuya paket göndermez; otomatik blok koymaz, sadece görsel yardımcıdır.

## GitHub'dan JAR alma
1. Bu klasörün içindeki dosyaları yeni bir GitHub deposuna yükle.
2. `Actions` sekmesinde `Build Fabric Mod` iş akışının tamamlanmasını bekle.
3. Başarılı çalışmanın `Artifacts` bölümünden `block-vurgulama-1.21.11` dosyasını indir.
4. ZIP içindeki `.jar` dosyasını Minecraft'ın `mods` klasörüne koy.
5. Fabric Loader 1.21.11, Java 21 ve Fabric API 1.21.11 kurulu olmalı.

## Yerel derleme
Java 21 ve Gradle 9.2.1 ile proje klasöründe:

```bash
gradle build
```

JAR: `build/libs/block-vurgulama-1.0.0.jar`

> Not: Bu kaynak proje için GitHub Actions derlemesi sağlanmıştır. İlk derlemede API/mapping uyumsuzluğu çıkarsa Actions logundaki ilk `error:` satırı üzerinden düzeltme yapılmalıdır.
