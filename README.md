# Blooms

Aplikasi konsol Java untuk mengelola data tanaman dan ulasan pelanggan. Project ini
menggunakan struktur berlapis sederhana:

```
src/
└── blooms/
    ├── Main.java              # Entry point + antarmuka CLI
    ├── config/
    │   └── Koneksi.java       # Konfigurasi koneksi MySQL
    ├── dao/
    │   ├── TanamanDAO.java    # CRUD tabel tanaman
    │   └── UlasanDAO.java     # CRUD tabel ulasan
    └── model/
        ├── Tanaman.java       # Model tanaman
        └── Ulasan.java        # Model ulasan
db/
├── schema.sql                 # Struktur database
└── seed.sql                   # Data contoh
```

## Kebutuhan

- JDK 17 atau lebih baru
- MySQL 8 atau lebih baru
- NetBeans (opsional) atau Apache Ant untuk build

## Setup database

```bash
mysql -u root -p < db/schema.sql
mysql -u root -p < db/seed.sql   # opsional, data contoh
```

## Konfigurasi koneksi

Default: `jdbc:mysql://localhost:3306/blooms`, user `root`, password kosong.
Nilai default dapat ditimpa dengan environment variable:

| Variable | Default |
|---|---|
| `BLOOMS_DB_URL` | `jdbc:mysql://localhost:3306/blooms?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Jakarta` |
| `BLOOMS_DB_USER` | `root` |
| `BLOOMS_DB_PASSWORD` | *(kosong)* |

Contoh di PowerShell:

```powershell
$env:BLOOMS_DB_USER = "blooms"
$env:BLOOMS_DB_PASSWORD = "rahasia"
```

## Build & jalankan

### NetBeans

Buka project, lalu jalankan **Run Project** (F6).

### Terminal

```bash
# Build JAR dengan Ant
ant clean jar
java -cp "dist/Blooms.jar;lib/mysql-connector-j-9.5.0.jar" blooms.Main
```

Di Linux/macOS, ganti `;` pada classpath dengan `:`.

Atau compile manual di PowerShell:

```powershell
New-Item -ItemType Directory -Force build\classes | Out-Null
$sources = Get-ChildItem -Recurse src -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -encoding UTF-8 -d build\classes -cp "lib\mysql-connector-j-9.5.0.jar" $sources
java -cp "build\classes;lib\mysql-connector-j-9.5.0.jar" blooms.Main
```

Di Linux/macOS:

```bash
javac --release 17 -encoding UTF-8 -d build/classes -cp "lib/mysql-connector-j-9.5.0.jar" $(find src -name "*.java")
java -cp "build/classes:lib/mysql-connector-j-9.5.0.jar" blooms.Main
```

## Fitur CLI

1. Lihat semua tanaman
2. Cari tanaman berdasarkan nama/deskripsi
3. Tambah tanaman
4. Ubah tanaman
5. Hapus tanaman (ulasan terkait ikut terhapus)
6. Lihat semua ulasan
7. Tambah ulasan
8. Hapus ulasan
