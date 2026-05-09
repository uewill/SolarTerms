package com.solarterms.app.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.solarterms.app.data.SolarTermsData
import com.solarterms.app.ui.components.SolarTermCard
import com.solarterms.app.ui.components.SolarTermsPager
import com.solarterms.app.ui.theme.SolarTermsTheme

@Composable
fun MainScreen() {
    var soundEnabled by remember { mutableStateOf(false) }
    
    val solarTerms = SolarTermsData.solarTerms
    val currentTerm = remember { SolarTermsData.getCurrentSolarTerm() }
    
    SolarTermsTheme {
        Scaffold(
            containerColor = Color.Transparent
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {
                SolarTermsPager(
                    solarTerms = solarTerms,
                    currentTerm = currentTerm,
                    soundEnabled = soundEnabled,
                    onSoundToggle = { soundEnabled = !soundEnabled }
                )
            }
        }
    }
}
