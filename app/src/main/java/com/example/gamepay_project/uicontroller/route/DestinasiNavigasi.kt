package com.example.gamepay_project.uicontroller.route

import com.example.gamepay_project.R

interface DestinasiNavigasi {
    val route: String
    val titleRes: Int
}

object DestinasiLogin : DestinasiNavigasi {
    override val route = "login"
    override val titleRes = R.string.login
}

object DestinasiRegister : DestinasiNavigasi {
    override val route = "register"
    override val titleRes = R.string.register
}

object DestinasiHome : DestinasiNavigasi {
    override val route = "home"
    override val titleRes = R.string.daftar_game
}

object DestinasiDetailGame : DestinasiNavigasi {
    override val route = "detail_game"
    override val titleRes = R.string.detail_game
    const val itemIdArg = "idGame"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEntryPesanan : DestinasiNavigasi {
    override val route = "entry_pesanan"
    override val titleRes = R.string.entry_pesanan
    const val itemIdArg = "idPaket"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiDetailPesanan : DestinasiNavigasi {
    override val route = "detail_pesanan"
    override val titleRes = R.string.detail_pesanan
    const val itemIdArg = "idPesanan"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiRiwayat : DestinasiNavigasi {
    override val route = "riwayat"
    override val titleRes = R.string.riwayat
}

object DestinasiStruk : DestinasiNavigasi {
    override val route = "struk"
    override val titleRes = R.string.struk
}

object DestinasiProfil : DestinasiNavigasi {
    override val route = "profil"
    override val titleRes = R.string.profil
}

object DestinasiHomeAdmin : DestinasiNavigasi {
    override val route = "home_admin"
    override val titleRes = R.string.daftar_game
}

object DestinasiEntryGame : DestinasiNavigasi {
    override val route = "entry_game"
    override val titleRes = R.string.entry_game
}

object DestinasiDetailGameAdmin : DestinasiNavigasi {
    override val route = "detail_game_admin"
    override val titleRes = R.string.detail_game
    const val itemIdArg = "idGame"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEditGame : DestinasiNavigasi {
    override val route = "edit_game"
    override val titleRes = R.string.edit_game
    const val itemIdArg = "idGame"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiPaketAdmin : DestinasiNavigasi {
    override val route = "paket_admin"
    override val titleRes = R.string.paket_admin
    const val itemIdArg = "idGame"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEntryPaket : DestinasiNavigasi {
    override val route = "entry_paket"
    override val titleRes = R.string.entry_paket
    const val itemIdArg = "idGame"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiEditPaket : DestinasiNavigasi {
    override val route = "edit_paket"
    override val titleRes = R.string.edit_paket
    const val itemIdArg = "idPaket"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiPesananAdmin : DestinasiNavigasi {
    override val route = "pesanan_admin"
    override val titleRes = R.string.pesanan_masuk
}

object DestinasiDetailPesananAdmin : DestinasiNavigasi {
    override val route = "detail_pesanan_admin"
    override val titleRes = R.string.detail_pesanan_admin
    const val itemIdArg = "idPesanan"
    val routeWithArgs = "$route/{$itemIdArg}"
}

object DestinasiPengguna : DestinasiNavigasi {
    override val route = "pengguna"
    override val titleRes = R.string.pengguna
}

object DestinasiEntryPengguna : DestinasiNavigasi {
    override val route = "entry_pengguna"
    override val titleRes = R.string.entry_pengguna
}

object DestinasiEditPengguna : DestinasiNavigasi {
    override val route = "edit_pengguna"
    override val titleRes = R.string.edit_pengguna
    const val itemIdArg = "idUser"
    val routeWithArgs = "$route/{$itemIdArg}"
}