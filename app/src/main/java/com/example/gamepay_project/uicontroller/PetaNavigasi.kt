package com.example.gamepay_project.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gamepay_project.apiservice.PeristiwaSesi
import com.example.gamepay_project.repositori.AplikasiGamePay
import com.example.gamepay_project.uicontroller.route.DestinasiDetailGame
import com.example.gamepay_project.uicontroller.route.DestinasiDetailGameAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiDetailPesanan
import com.example.gamepay_project.uicontroller.route.DestinasiDetailPesananAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiEditGame
import com.example.gamepay_project.uicontroller.route.DestinasiEditPaket
import com.example.gamepay_project.uicontroller.route.DestinasiEditPengguna
import com.example.gamepay_project.uicontroller.route.DestinasiEntryGame
import com.example.gamepay_project.uicontroller.route.DestinasiEntryPaket
import com.example.gamepay_project.uicontroller.route.DestinasiEntryPengguna
import com.example.gamepay_project.uicontroller.route.DestinasiEntryPesanan
import com.example.gamepay_project.uicontroller.route.DestinasiHome
import com.example.gamepay_project.uicontroller.route.DestinasiHomeAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiLogin
import com.example.gamepay_project.uicontroller.route.DestinasiPaketAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiPengguna
import com.example.gamepay_project.uicontroller.route.DestinasiPesananAdmin
import com.example.gamepay_project.uicontroller.route.DestinasiProfil
import com.example.gamepay_project.uicontroller.route.DestinasiRegister
import com.example.gamepay_project.uicontroller.route.DestinasiRiwayat
import com.example.gamepay_project.uicontroller.route.DestinasiStruk
import com.example.gamepay_project.view.BilahNavigasi
import com.example.gamepay_project.view.DetailGameAdminScreen
import com.example.gamepay_project.view.DetailGameScreen
import com.example.gamepay_project.view.DetailPesananAdminScreen
import com.example.gamepay_project.view.DetailPesananScreen
import com.example.gamepay_project.view.EditGameScreen
import com.example.gamepay_project.view.EditPaketScreen
import com.example.gamepay_project.view.EditPenggunaScreen
import com.example.gamepay_project.view.EntryGameScreen
import com.example.gamepay_project.view.EntryPaketScreen
import com.example.gamepay_project.view.EntryPenggunaScreen
import com.example.gamepay_project.view.EntryPesananScreen
import com.example.gamepay_project.view.HomeAdminScreen
import com.example.gamepay_project.view.HomeScreen
import com.example.gamepay_project.view.LoginScreen
import com.example.gamepay_project.view.PaketAdminScreen
import com.example.gamepay_project.view.PenggunaScreen
import com.example.gamepay_project.view.PesananAdminScreen
import com.example.gamepay_project.view.ProfilScreen
import com.example.gamepay_project.view.RegisterScreen
import com.example.gamepay_project.view.RiwayatScreen
import com.example.gamepay_project.view.StrukScreen

@Composable
fun GamePayApp(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    val aplikasi = LocalContext.current.applicationContext as AplikasiGamePay
    var ruteAwal by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) { // tentukan halaman awal dari sesi tersimpan (REQ-AUTH-04)
        ruteAwal = when (aplikasi.container.repositoryAuth.peran()) {
            "ADMIN" -> DestinasiHomeAdmin.route
            "PELANGGAN" -> DestinasiHome.route
            else -> DestinasiLogin.route
        }
    }

    LaunchedEffect(Unit) { // refresh token gagal, kembali ke Login
        PeristiwaSesi.berakhir.collect { navController.navigate(DestinasiLogin.route) { popUpTo(0) } }
    }

    ruteAwal?.let { HostNavigasi(navController = navController, ruteAwal = it, modifier = modifier) }
}

fun NavHostController.pindahTab(rute: String) {
    navigate(rute) { popUpTo(graph.startDestinationId); launchSingleTop = true }
}

@Composable
fun HostNavigasi(
    navController: NavHostController,
    ruteAwal: String,
    modifier: Modifier = Modifier
) {
    val barPelanggan: @Composable (String) -> Unit = { rute ->
        BilahNavigasi(admin = false, ruteAktif = rute, onPilih = { navController.pindahTab(it) })
    }
    val barAdmin: @Composable (String) -> Unit = { rute ->
        BilahNavigasi(admin = true, ruteAktif = rute, onPilih = { navController.pindahTab(it) })
    }
    val keBeranda: (String) -> Unit = { peran ->
        navController.navigate(if (peran == "ADMIN") DestinasiHomeAdmin.route else DestinasiHome.route) { popUpTo(0) }
    }
    val kembali: () -> Unit = { navController.popBackStack() }

    NavHost(navController = navController, startDestination = ruteAwal, modifier = modifier) {
        composable(DestinasiLogin.route) {
            LoginScreen(navigateToHome = keBeranda, navigateToRegister = { navController.navigate(DestinasiRegister.route) })
        }
        composable(DestinasiRegister.route) { RegisterScreen(navigateBack = kembali) }

        // ===== Pelanggan =====
        composable(DestinasiHome.route) {
            HomeScreen(
                navigateToDetailGame = { navController.navigate("${DestinasiDetailGame.route}/$it") },
                bottomBar = { barPelanggan(DestinasiHome.route) }
            )
        }
        composable(
            DestinasiDetailGame.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetailGame.itemIdArg) { type = NavType.IntType })
        ) {
            DetailGameScreen(
                navigateToEntryPesanan = { navController.navigate("${DestinasiEntryPesanan.route}/$it") },
                navigateBack = kembali
            )
        }
        composable(
            DestinasiEntryPesanan.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEntryPesanan.itemIdArg) { type = NavType.IntType })
        ) {
            EntryPesananScreen(
                navigateToDetailPesanan = { id ->
                    navController.navigate("${DestinasiDetailPesanan.route}/$id") { popUpTo(DestinasiHome.route) }
                },
                navigateBack = kembali
            )
        }
        composable(
            DestinasiDetailPesanan.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetailPesanan.itemIdArg) { type = NavType.IntType })
        ) {
            DetailPesananScreen(navigateBack = kembali)
        }
        composable(DestinasiRiwayat.route) {
            RiwayatScreen(
                navigateToDetail = { navController.navigate("${DestinasiDetailPesanan.route}/$it") },
                bottomBar = { barPelanggan(DestinasiRiwayat.route) }
            )
        }
        composable(DestinasiStruk.route) { StrukScreen(bottomBar = { barPelanggan(DestinasiStruk.route) }) }
        composable(DestinasiProfil.route) {
            ProfilScreen(
                navigateToLogin = { navController.navigate(DestinasiLogin.route) { popUpTo(0) } },
                bottomBar = { barPelanggan(DestinasiProfil.route) } // untuk Admin ganti ke barAdmin(...)
            )
        }

        // ===== Admin: Kelola Game (pola Home, Entry, Detail, Edit seperti contoh) =====
        composable(DestinasiHomeAdmin.route) {
            HomeAdminScreen(
                navigateToEntryGame = { navController.navigate(DestinasiEntryGame.route) },
                navigateToDetailGame = { navController.navigate("${DestinasiDetailGameAdmin.route}/$it") },
                bottomBar = { barAdmin(DestinasiHomeAdmin.route) }
            )
        }
        composable(DestinasiEntryGame.route) { EntryGameScreen(navigateBack = kembali) }
        composable(
            DestinasiDetailGameAdmin.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetailGameAdmin.itemIdArg) { type = NavType.IntType })
        ) { entry ->
            val idGame = entry.arguments!!.getInt(DestinasiDetailGameAdmin.itemIdArg)
            DetailGameAdminScreen(
                navigateToEditItem = { navController.navigate("${DestinasiEditGame.route}/$it") },
                navigateToPaket = { navController.navigate("${DestinasiPaketAdmin.route}/$idGame") },
                navigateBack = kembali
            )
        }
        composable(
            DestinasiEditGame.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditGame.itemIdArg) { type = NavType.IntType })
        ) {
            EditGameScreen(navigateBack = kembali, onNavigateUp = { navController.navigateUp() })
        }

        // ===== Admin: Paket =====
        composable(
            DestinasiPaketAdmin.routeWithArgs,
            arguments = listOf(navArgument(DestinasiPaketAdmin.itemIdArg) { type = NavType.IntType })
        ) { entry ->
            val idGame = entry.arguments!!.getInt(DestinasiPaketAdmin.itemIdArg)
            PaketAdminScreen(
                navigateToEntryPaket = { navController.navigate("${DestinasiEntryPaket.route}/$idGame") },
                navigateToEditPaket = { navController.navigate("${DestinasiEditPaket.route}/$it") },
                navigateBack = kembali
            )
        }
        composable(
            DestinasiEntryPaket.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEntryPaket.itemIdArg) { type = NavType.IntType })
        ) {
            EntryPaketScreen(navigateBack = kembali)
        }
        composable(
            DestinasiEditPaket.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditPaket.itemIdArg) { type = NavType.IntType })
        ) {
            EditPaketScreen(navigateBack = kembali)
        }

        // ===== Admin: Pesanan Masuk dan Pengguna =====
        composable(DestinasiPesananAdmin.route) {
            PesananAdminScreen(
                navigateToDetail = { navController.navigate("${DestinasiDetailPesananAdmin.route}/$it") },
                bottomBar = { barAdmin(DestinasiPesananAdmin.route) }
            )
        }
        composable(
            DestinasiDetailPesananAdmin.routeWithArgs,
            arguments = listOf(navArgument(DestinasiDetailPesananAdmin.itemIdArg) { type = NavType.IntType })
        ) {
            DetailPesananAdminScreen(navigateBack = kembali)
        }
        composable(DestinasiPengguna.route) {
            PenggunaScreen(
                navigateToEntry = { navController.navigate(DestinasiEntryPengguna.route) },
                navigateToEdit = { navController.navigate("${DestinasiEditPengguna.route}/$it") },
                bottomBar = { barAdmin(DestinasiPengguna.route) }
            )
        }
        composable(DestinasiEntryPengguna.route) { EntryPenggunaScreen(navigateBack = kembali) }
        composable(
            DestinasiEditPengguna.routeWithArgs,
            arguments = listOf(navArgument(DestinasiEditPengguna.itemIdArg) { type = NavType.IntType })
        ) {
            EditPenggunaScreen(navigateBack = kembali)
        }
    }
}