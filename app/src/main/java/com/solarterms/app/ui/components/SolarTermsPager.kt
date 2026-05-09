package com.solarterms.app.ui.components

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.solarterms.app.data.SolarTerm
import com.solarterms.app.ui.theme.*

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun SolarTermsPager(
    solarTerms: List<SolarTerm>,
    currentTerm: SolarTerm,
    soundEnabled: Boolean,
    onSoundToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val initialPage = solarTerms.indexOf(currentTerm).coerceAtLeast(0)
    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { solarTerms.size }
    )
    
    var selectedTerm by remember { mutableStateOf(currentTerm) }
    
    LaunchedEffect(pagerState.currentPage) {
        selectedTerm = solarTerms[pagerState.currentPage]
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(BackgroundStart, BackgroundEnd)
                )
            )
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(48.dp))
        
        Text(
            text = selectedTerm.season.displayName + "季",
            style = MaterialTheme.typography.titleLarge,
            color = TextTertiary
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "${selectedTerm.startMonth}月${selectedTerm.startDay}日 - ${selectedTerm.endMonth}月${selectedTerm.endDay}日",
            style = MaterialTheme.typography.bodyMedium,
            color = TextTertiary
        )
        
        Spacer(modifier = Modifier.height(24.dp))
        
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            pageSpacing = 16.dp
        ) { page ->
            val term = solarTerms[page]
            SolarTermCard(
                solarTerm = term,
                isCurrentPage = page == pagerState.currentPage
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(solarTerms.size) { index ->
                val isSelected = index == pagerState.currentPage
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(if (isSelected) 10.dp else 6.dp)
                        .clip(CircleShape)
                        .background(
                            if (isSelected) solarTerms[index].primaryColor
                            else TextTertiary.copy(alpha = 0.3f)
                        )
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        IconButton(
            onClick = onSoundToggle,
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .background(CardBackground)
        ) {
            Icon(
                imageVector = if (soundEnabled) Icons.Default.VolumeUp else Icons.Default.VolumeOff,
                contentDescription = "音效开关",
                tint = if (soundEnabled) solarTerms[pagerState.currentPage].primaryColor else TextTertiary,
                modifier = Modifier.size(28.dp)
            )
        }
        
        Spacer(modifier = Modifier.height(32.dp))
    }
}

@Composable
fun SolarTermCard(
    solarTerm: SolarTerm,
    isCurrentPage: Boolean,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        backgroundColor = solarTerm.primaryColor.copy(alpha = 0.15f)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SolarTermAnimation(
                solarTerm = solarTerm,
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = solarTerm.name,
                style = MaterialTheme.typography.displayMedium,
                color = TextPrimary,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = "第${solarTerm.id}节气",
                style = MaterialTheme.typography.bodyMedium,
                color = TextTertiary
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = solarTerm.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            HorizontalDivider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                color = CardBorder
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            InfoSection(
                title = "传统习俗",
                content = solarTerm.traditional,
                color = solarTerm.primaryColor
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            InfoSection(
                title = "节气民俗",
                content = solarTerm.customs,
                color = solarTerm.secondaryColor
            )
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
private fun InfoSection(
    title: String,
    content: String,
    color: androidx.compose.ui.graphics.Color
) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        backgroundColor = color.copy(alpha = 0.1f),
        borderColor = color.copy(alpha = 0.3f),
        cornerRadius = 16.dp
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = color,
                fontWeight = FontWeight.SemiBold
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = content,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )
        }
    }
}
