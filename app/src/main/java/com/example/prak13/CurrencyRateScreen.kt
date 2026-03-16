package com.example.prak13

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class Trend {
    UP, DOWN, NEUTRAL
}

@Composable
fun CurrencyRateScreen(viewModel: CurrencyViewModel = viewModel()) {
    val currentRate by viewModel.usdRate.collectAsStateWithLifecycle()

    var previousRate by remember { mutableStateOf(currentRate) }
    var currentTrend by remember { mutableStateOf(Trend.NEUTRAL) }
    var showTrend by remember { mutableStateOf(false) }


    val scope = rememberCoroutineScope()


    LaunchedEffect(currentRate) {
        currentTrend = when {
            currentRate > previousRate -> Trend.UP
            currentRate < previousRate -> Trend.DOWN
            else -> Trend.NEUTRAL
        }


        showTrend = true
        previousRate = currentRate

        delay(2000)
        showTrend = false
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "USD → RUB",
            fontSize = 24.sp,
            color = Color.Gray
        )

        Text(
            text = "%.2f".format(currentRate),
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        AnimatedVisibility(
            visible = showTrend,
            enter = fadeIn(animationSpec = tween(500)) +
                    slideInVertically(animationSpec = tween(500)),
            exit = fadeOut(animationSpec = tween(500)) +
                    slideOutVertically(animationSpec = tween(500))
        ) {
            when (currentTrend) {
                Trend.UP -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.ArrowUpward,
                            contentDescription = "Курс вырос",
                            tint = Color.Green,
                            modifier = Modifier.size(48.dp)
                        )
                        Text("Растет", color = Color.Green, fontSize = 18.sp)
                    }
                }
                Trend.DOWN -> {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            imageVector = Icons.Default.ArrowDownward,
                            contentDescription = "Курс упал",
                            tint = Color.Red,
                            modifier = Modifier.size(48.dp)
                        )
                        Text("Падает", color = Color.Red, fontSize = 18.sp)
                    }
                }
                Trend.NEUTRAL -> {

                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))


        Button(
            onClick = {
                scope.launch {
                    viewModel.generateNewRate()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.Refresh,
                contentDescription = null,
                modifier = Modifier.size(ButtonDefaults.IconSize)
            )
            Spacer(modifier = Modifier.size(ButtonDefaults.IconSpacing))
            Text("Обновить сейчас")
        }
    }
}