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
- **Container Dependensi** (`f541997`): Container dependensi jaringan dan repository serta class Application GamePay.

### 📅 Minggu 6 (27 Desember 2026 - 29 Desember 2026)

- **State UI & Helper Load Data** (`89ad7b1`): State status UI generik dan helper pembungkus load data.
- **ViewModel Autentikasi** (`9866a74`, `78d9136`): ViewModel alur login dan register.
- **ViewModel Fitur Pelanggan** (`63c71ab`, `d45f09c`, `b7a12af`, `fe54832`, `a4de893`): List dan pencarian game di beranda, detail game dan list paket, pembuatan pesanan baru, detail pesanan (upload bukti, ubah status, simpan struk), serta riwayat pesanan dengan filter status.
- **ViewModel Profil** (`e7fb142`, `5941ca4`): Cek dan edit profil serta logout.
- **ViewModel Admin** (`5838bb7`, `d5f4bfc`, `3f18497`): Edit game, detail dan hapus game, serta kumpulan ViewModel untuk pengelolaan data di sisi admin.
- **Penyedia ViewModel & Navigasi** (`9e555ac`, `404f15e`, `b61e914`, `09176d7`): Factory penyedia semua ViewModel, kontrak rute destinasi, root navigasi dengan pindah tab dan mapping rute, serta pembaruan MainActivity.
- **Sinkronisasi Repository** (`b550a2e`): Merge remote-tracking branch origin/master.
- **Komponen UI Bersama** (`3383fcc`, `3b42e82`, `54bf898`): Top bar dan tombol back, komponen umum (chip status, banner simulasi, bottom bar), serta kerangka tata letak layar.
- **Tampilan Autentikasi** (`1af752b`): Halaman login.
- **Tampilan Pelanggan** (`c228b14`, `66b1180`, `bbceaaa`, `06ec31a`): Beranda list game, form buat pesanan, detail pesanan dengan upload bukti dan tombol aksi status, serta detail game, riwayat, struk, dan profil.
- **Tampilan Admin** (`24d7f78`, `dc6e366`): Pengelolaan game dan paket, serta pengelolaan pesanan masuk dan pengguna.
- **Tampilan** (`9d92c32`): Mengubah tapilan keseluruhannya.
