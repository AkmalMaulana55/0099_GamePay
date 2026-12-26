## Progress Mingguan (Weekly Progress)

Berikut adalah linimasa pengembangan aplikasi Android GamePay yang direkonstruksi secara riil berdasarkan riwayat git commit:

### 📅 Minggu 1 (22 November 2026 - 28 November 2026)

- **Inisialisasi Repository** (`6a27e60`): Initial commit.

### 📅 Minggu 2 (29 November 2026 - 5 Desember 2026)

### 📅 Minggu 3 (6 Desember 2026 - 12 Desember 2026)

### 📅 Minggu 4 (13 Desember 2026 - 19 Desember 2026)

### 📅 Minggu 5 (20 Desember 2026 - 26 Desember 2026)

- **Setup Project Android** (`4dd433e`, `ad3579b`): Setup project Compose dan penambahan izin internet.
- **Resource Aplikasi** (`8b1f5cd`, `7540221`): Penambahan dimens.xml dan pengisian strings.xml.
- **Pembungkus Respons API** (`d8b0949`): Penambahan pembungkus respons API.
- **Model Data** (`2c8541b`, `f131d83`, `935b3e4`, `a4dc56d`): Model Game, Paket, Pesanan (beserta payload transaksi dan daftar status), serta User, Auth, dan Profil, lengkap dengan state formnya.
- **Interface Endpoint API** (`5a049a7`, `91cc073`): Service API untuk game, paket, pesanan, user, dan profil, serta login, register, dan refresh token.
- **Keamanan Jaringan & Sesi** (`4b80432`, `d5baa4e`): Event sesi habis, interceptor Bearer token, authenticator refresh token otomatis, dan penyimpanan sesi token serta role dengan DataStore.
- **Sinkronisasi Repository** (`0af1004`): Merge remote-tracking branch origin/master.
- **Utilitas File & Format** (`af74fdd`): Cek dan salin bukti bayar, struk .txt, serta format rupiah dan tanggal.
- **Repository & Implementasi Jaringan** (`765c93a`, `8fd5ac6`, `da8a840`, `5e232df`, `570a0b1`): Repository dan implementasi jaringan untuk data game, paket, pesanan, user dan profil, serta login, register, dan logout.
