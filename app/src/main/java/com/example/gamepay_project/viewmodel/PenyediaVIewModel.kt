package com.example.gamepay_project.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.gamepay_project.repositori.AplikasiGamePay

fun CreationExtras.aplikasiGamePay(): AplikasiGamePay =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiGamePay)

object PenyediaViewModel {
    val Factory = viewModelFactory {
        initializer { LoginViewModel(aplikasiGamePay().container.repositoryAuth) }
        initializer { RegisterViewModel(aplikasiGamePay().container.repositoryAuth) }
        initializer { HomeViewModel(aplikasiGamePay().container.repositoryGame) }
        initializer {
            DetailGameViewModel(
                createSavedStateHandle(),
                aplikasiGamePay().container.repositoryGame,
                aplikasiGamePay().container.repositoryPaket
            )
        }
        initializer {
            EntryPesananViewModel(
                createSavedStateHandle(),
                aplikasiGamePay().container.repositoryPaket,
                aplikasiGamePay().container.repositoryPesanan
            )
        }
        initializer { DetailPesananViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryPesanan) }
        initializer { RiwayatViewModel(aplikasiGamePay().container.repositoryPesanan) }
        initializer { ProfilViewModel(aplikasiGamePay().container.repositoryUser, aplikasiGamePay().container.repositoryAuth) }

        // Admin: Game
        initializer { EntryGameViewModel(aplikasiGamePay().container.repositoryGame) }
        initializer { DetailGameAdminViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryGame) }
        initializer { EditGameViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryGame) }

        // Admin: Paket
        initializer { PaketAdminViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryPaket) }
        initializer { EntryPaketViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryPaket) }
        initializer { EditPaketViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryPaket) }

        // Admin: Pengguna
        initializer { PenggunaViewModel(aplikasiGamePay().container.repositoryUser) }
        initializer { EntryPenggunaViewModel(aplikasiGamePay().container.repositoryUser) }
        initializer { EditPenggunaViewModel(createSavedStateHandle(), aplikasiGamePay().container.repositoryUser) }
    }
}