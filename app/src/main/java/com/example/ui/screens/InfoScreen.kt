package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Android
import androidx.compose.material.icons.filled.Download
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.components.InstagramBrandIcon
import com.example.ui.components.TikTokBrandIcon
import com.example.ui.components.WhatsAppBrandIcon
import com.example.ui.theme.EmeraldBuy
import com.example.ui.theme.EmeraldGlowBgEnd
import com.example.ui.theme.EmeraldGlowBgStart
import com.example.ui.theme.EmeraldIconLight
import com.example.ui.theme.EmeraldTextLight
import com.example.ui.theme.LocalDevMartColors
import com.example.ui.theme.WhatsAppGreenEnd
import com.example.ui.theme.WhatsAppGreenStart

@Composable
fun InfoScreen(
    onOpenWhatsApp: () -> Unit,
    onOpenInstagram: () -> Unit,
    onOpenTikTok: () -> Unit,
    onShareApp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current
    var showApkDialog by remember { mutableStateOf(false) }

    if (showApkDialog) {
        AlertDialog(
            onDismissRequest = { showApkDialog = false },
            title = {
                Text(
                    text = stringResource(R.string.info_apk_dialog_title),
                    style = MaterialTheme.typography.titleLarge
                )
            },
            text = {
                Text(
                    text = stringResource(R.string.info_apk_dialog_body),
                    style = MaterialTheme.typography.bodyMedium
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        showApkDialog = false
                        onShareApp()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = EmeraldBuy)
                ) {
                    Text(stringResource(R.string.info_apk_share))
                }
            },
            dismissButton = {
                TextButton(onClick = { showApkDialog = false }) {
                    Text(stringResource(R.string.info_apk_close))
                }
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier
                .widthIn(max = 760.dp)
                .fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            color = colors.bgCard,
            border = BorderStroke(1.dp, colors.borderSubtle),
            shadowElevation = 6.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp, vertical = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = stringResource(R.string.info_disclaimer_title),
                    style = MaterialTheme.typography.headlineMedium.copy(
                        letterSpacing = 0.8.sp,
                        fontWeight = FontWeight.ExtraBold
                    ),
                    color = colors.textHeading,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = stringResource(R.string.info_disclaimer_body),
                    style = MaterialTheme.typography.bodyLarge,
                    color = colors.textMain,
                    textAlign = TextAlign.Start
                )

                Spacer(modifier = Modifier.height(48.dp))

                // Glowing Download APK button matching the HTML styling
                Surface(
                    onClick = { showApkDialog = true },
                    modifier = Modifier
                        .shadow(
                            elevation = 14.dp,
                            shape = RoundedCornerShape(12.dp),
                            ambientColor = EmeraldBuy,
                            spotColor = EmeraldBuy
                        )
                        .testTag("info_download_apk_button"),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.5.dp, EmeraldBuy),
                    color = Color.Transparent
                ) {
                    Row(
                        modifier = Modifier
                            .background(
                                Brush.linearGradient(
                                    listOf(EmeraldGlowBgStart, EmeraldGlowBgEnd)
                                )
                            )
                            .padding(horizontal = 24.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Android,
                            contentDescription = null,
                            tint = EmeraldTextLight,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = buildAnnotatedString {
                                withStyle(SpanStyle(color = Color.White)) {
                                    append("DOWNLOAD ")
                                }
                                withStyle(SpanStyle(color = EmeraldTextLight)) {
                                    append("APK")
                                }
                            },
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontSize = 15.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp
                            )
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(
                            imageVector = Icons.Filled.Download,
                            contentDescription = null,
                            tint = EmeraldIconLight,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                // Social links row
                Row(
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .shadow(8.dp, RoundedCornerShape(14.dp))
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(WhatsAppGreenStart, WhatsAppGreenEnd)
                                )
                            )
                            .clickable(onClick = onOpenWhatsApp)
                            .testTag("info_social_wa"),
                        contentAlignment = Alignment.Center
                    ) {
                        WhatsAppBrandIcon(color = Color.White, iconSize = 28.dp)
                    }

                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .shadow(8.dp, RoundedCornerShape(14.dp))
                            .clip(RoundedCornerShape(14.dp))
                            .background(
                                Brush.linearGradient(
                                    listOf(
                                        Color(0xFFFDF497),
                                        Color(0xFFFD5949),
                                        Color(0xFFD6249F),
                                        Color(0xFF285AEB)
                                    )
                                )
                            )
                            .clickable(onClick = onOpenInstagram)
                            .testTag("info_social_ig"),
                        contentAlignment = Alignment.Center
                    ) {
                        InstagramBrandIcon(color = Color.White, iconSize = 28.dp)
                    }

                    Box(
                        modifier = Modifier
                            .size(54.dp)
                            .shadow(8.dp, RoundedCornerShape(14.dp))
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.Black)
                            .clickable(onClick = onOpenTikTok)
                            .testTag("info_social_tt"),
                        contentAlignment = Alignment.Center
                    ) {
                        TikTokBrandIcon(iconSize = 28.dp)
                    }
                }
            }
        }
    }
}
