package com.example.gamepay_project.penyimpanan

import android.content.Context
import android.net.Uri
import android.provider.OpenableColumns
import com.example.gamepay_project.modeldata.DataPesanan
import com.example.gamepay_project.modeldata.labelStatus
import java.io.File
import java.io.FileNotFoundException
import java.text.NumberFormat
import java.time.Instant
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale

object PenyimpananFile {
    private const val MAKS = 2 * 1024 * 1024

    fun validasiGambar(context: Context, uri: Uri): String? {
        val tipe = context.contentResolver.getType(uri)
        if (tipe != "image/jpeg" && tipe != "image/png") return "File harus JPG atau PNG"
        val ukuran = context.contentResolver.query(uri, null, null, null, null)?.use { c ->
            c.moveToFirst()
            c.getLong(c.getColumnIndexOrThrow(OpenableColumns.SIZE))
        } ?: 0L
        return if (ukuran > MAKS) "Ukuran file maksimal 2 MB" else null
    }

    // Salin gambar pilihan ke penyimpanan internal aplikasi
    fun salinBukti(context: Context, uri: Uri, idPesanan: Int): File {
        val ext = if (context.contentResolver.getType(uri) == "image/png") "png" else "jpg"
        val folder = File(context.filesDir, "bukti").apply { mkdirs() }
        val file = File(folder, "bukti_$idPesanan.$ext")
        context.contentResolver.openInputStream(uri)!!.use { i -> file.outputStream().use { o -> i.copyTo(o) } }
        return file
    }

    // Isi struk: nomor, tanggal, game, paket, ID akun, total, status
    fun simpanStruk(context: Context, p: DataPesanan): File {
        val folder = File(context.filesDir, "struk").apply { mkdirs() }
        val file = File(folder, "struk_${p.nomor}.txt")
        file.writeText(buildString {
            appendLine("===== STRUK GAMEPAY (SIMULASI) =====")
            appendLine("Nomor Pesanan : ${p.nomor}")
            appendLine("Tanggal       : ${tanggalIndonesia(p.createdAt)}")
            appendLine("Game          : ${p.namaGame}")
            appendLine("Paket         : ${p.namaPaket}")
            appendLine("ID Akun Game  : ${p.idAkunGame}")
            appendLine("Total         : ${rupiah(p.total)}")
            appendLine("Status        : ${labelStatus(p.status)}")
        })
        return file
    }

    fun daftarStruk(context: Context): List<File> =
        File(context.filesDir, "struk").listFiles()?.sortedByDescending { it.lastModified() } ?: emptyList()

    fun bacaStruk(context: Context, nama: String): Result<String> = runCatching {
        val file = File(File(context.filesDir, "struk"), nama)
        if (!file.exists()) throw FileNotFoundException("Struk tidak ditemukan")
        file.readText()
    }
}

fun rupiah(angka: Int): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
        .apply { maximumFractionDigits = 0 }
        .format(angka)

fun tanggalIndonesia(iso: String): String {
    val instant = runCatching { Instant.parse(iso) }.getOrNull() ?: return iso
    val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy HH:mm", Locale.forLanguageTag("id-ID"))
    return instant.atZone(ZoneId.systemDefault()).format(formatter)
}