package com.example.gamepay_project.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SkemaGelap = darkColorScheme(
    primary = Amber,
    onPrimary = TeksDiAtasAmber,
    primaryContainer = Color(0xFF2B2412),
    onPrimaryContainer = Color(0xFFFDE9B8),
    secondary = AmberTerang,
    onSecondary = TeksDiAtasAmber,
    secondaryContainer = Color(0xFF3D2E0F),
    onSecondaryContainer = Amber,
    background = LatarGelap,
    onBackground = TeksUtama,
    surface = LatarGelap,
    onSurface = TeksUtama,
    surfaceVariant = PermukaanGelap,
    onSurfaceVariant = TeksRedup,
    surfaceContainerLowest = PermukaanCekung,
    surfaceContainerLow = PermukaanGelap,
    surfaceContainer = PermukaanGelap,
    surfaceContainerHigh = PermukaanGelap,
    surfaceContainerHighest = PermukaanGelap,
    outline = GarisTepi,
    outlineVariant = GarisTepi,
    error = Merah,
    onError = Color.White
)

private val BentukGamePay = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

// Nama fungsi ini harus sama dengan yang dipanggil di MainActivity (samakan dengan nama di Theme.kt lamamu)
@Composable
fun GamePay_ProjectTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SkemaGelap,
        typography = Typography,
        shapes = BentukGamePay,
        content = content
    )
}