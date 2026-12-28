package com.example.gamepay_project.view

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarScrollBehavior
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import com.example.gamepay_project.R
import com.example.gamepay_project.ui.theme.Amber
import com.example.gamepay_project.ui.theme.GarisTepi
import com.example.gamepay_project.ui.theme.PermukaanGelap
import com.example.gamepay_project.ui.theme.TeksUtama

// Header halaman: tombol kembali kotak (bila perlu), label kecil monospace, judul besar dengan kata terakhir beraksen amber.
// Parameter sama dengan versi lama, jadi pemanggilan di semua layar tidak perlu diubah.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamePayTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    modifier: Modifier = Modifier,
    scrollBehavior: TopAppBarScrollBehavior? = null,
    navigateUp: () -> Unit = {}
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        if (canNavigateBack) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(PermukaanGelap)
                    .border(1.dp, GarisTepi, RoundedCornerShape(14.dp))
                    .clickable(onClick = navigateUp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = stringResource(R.string.kembali),
                    tint = TeksUtama
                )
            }
            Spacer(Modifier.height(16.dp))
        }
        Text(
            text = stringResource(R.string.app_name).uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = Amber
        )
        Spacer(Modifier.height(4.dp))
        JudulBerwarna(title)
    }
}

// Judul besar: semua kata putih, kata terakhir amber (teksnya tetap sama persis)
@Composable
fun JudulBerwarna(teks: String, modifier: Modifier = Modifier) {
    val kata = teks.trim().split(" ")
    val bertanda = buildAnnotatedString {
        if (kata.size > 1) append(kata.dropLast(1).joinToString(" ") + " ")
        withStyle(SpanStyle(color = Amber)) { append(kata.last()) }
    }
    Text(text = bertanda, style = MaterialTheme.typography.headlineLarge, modifier = modifier)
}