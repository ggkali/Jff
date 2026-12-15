package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.SubcomposeAsyncImage
import com.example.R
import com.example.model.GamePortal
import com.example.ui.theme.LocalDevMartColors

@Composable
fun GameScreen(
    games: List<GamePortal>,
    onOpenGame: (GamePortal) -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalDevMartColors.current

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier.widthIn(max = 760.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(R.string.game_section_title),
                    style = MaterialTheme.typography.titleLarge,
                    color = colors.textHeading
                )
                Text(
                    text = stringResource(R.string.game_open_hint),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.textMuted
                )
            }

            games.forEachIndexed { index, game ->
                GamePortalBannerCard(
                    game = game,
                    index = index,
                    onClick = { onOpenGame(game) }
                )
            }
        }
    }
}

@Composable
private fun GamePortalBannerCard(
    game: GamePortal,
    index: Int,
    onClick: () -> Unit
) {
    val colors = LocalDevMartColors.current
    val fallbackPalettes = listOf(
        listOf(Color(0xFF312E81), Color(0xFF6366F1)),
        listOf(Color(0xFF9D174D), Color(0xFFEC4899)),
        listOf(Color(0xFF065F46), Color(0xFF10B981)),
        listOf(Color(0xFF1E3A8A), Color(0xFF3B82F6))
    )
    val palette = fallbackPalettes[index % fallbackPalettes.size]

    Surface(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(126.dp)
            .testTag("game_card_${game.title.lowercase()}"),
        shape = RoundedCornerShape(16.dp),
        color = colors.bgPlaceholder,
        shadowElevation = 6.dp
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            SubcomposeAsyncImage(
                model = game.image,
                contentDescription = game.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
                loading = {
                    GameBannerFallback(title = game.title, palette = palette)
                },
                error = {
                    GameBannerFallback(title = game.title, palette = palette)
                }
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.62f))
                        )
                    )
                    .padding(horizontal = 14.dp, vertical = 10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = game.title,
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = Color.White
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                        contentDescription = null,
                        tint = Color.White.copy(alpha = 0.9f),
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun GameBannerFallback(
    title: String,
    palette: List<Color>
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.linearGradient(palette))
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Filled.SportsEsports,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.size(34.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = Color.White
            )
        }
    }
}
