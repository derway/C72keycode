package com.example.c72keycode

import android.os.Build
import android.os.Bundle
import android.view.KeyEvent
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.c72keycode.ui.theme.C72keycodeTheme

/** 一次按鍵事件的擷取結果 */
data class KeyInfo(
    val keyCode: Int,
    val keyName: String,
    val scanCode: Int,
    val action: String,
    val repeatCount: Int
)

class MainActivity : ComponentActivity() {
    private var keyInfoState by mutableStateOf<KeyInfo?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            C72keycodeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    KeyCodeScreen(
                        keyInfo = keyInfoState,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        keyInfoState = event?.toKeyInfo() ?: KeyInfo(
            keyCode = keyCode,
            keyName = KeyEvent.keyCodeToString(keyCode),
            scanCode = 0,
            action = "DOWN",
            repeatCount = 0
        )
        return super.onKeyDown(keyCode, event)
    }

    override fun onKeyUp(keyCode: Int, event: KeyEvent?): Boolean {
        event?.let { keyInfoState = it.toKeyInfo() }
        return super.onKeyUp(keyCode, event)
    }

    private fun KeyEvent.toKeyInfo() = KeyInfo(
        keyCode = keyCode,
        keyName = KeyEvent.keyCodeToString(keyCode),
        scanCode = scanCode,
        action = when (action) {
            KeyEvent.ACTION_DOWN -> "DOWN"
            KeyEvent.ACTION_UP -> "UP"
            KeyEvent.ACTION_MULTIPLE -> "MULTIPLE"
            else -> action.toString()
        },
        repeatCount = repeatCount
    )
}

@Composable
fun KeyCodeScreen(keyInfo: KeyInfo?, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        KeyCodeCard(keyInfo)
        Spacer(Modifier.height(16.dp))
        HardwareInfoCard()
    }
}

@Composable
private fun KeyCodeCard(keyInfo: KeyInfo?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (keyInfo == null) {
                Text("請按鍵測試", fontSize = 36.sp, fontWeight = FontWeight.Bold)
            } else {
                Text(
                    text = keyInfo.keyCode.toString(),
                    fontSize = 72.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = keyInfo.keyName,
                    fontSize = 18.sp,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(Modifier.height(12.dp))
                InfoRow("動作", keyInfo.action)
                InfoRow("Scan Code", keyInfo.scanCode.toString())
                InfoRow("重複次數", keyInfo.repeatCount.toString())
            }
        }
    }
}

@Composable
private fun HardwareInfoCard() {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                "硬體資訊",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            InfoRow("製造商", Build.MANUFACTURER)
            InfoRow("品牌", Build.BRAND)
            InfoRow("型號", Build.MODEL)
            InfoRow("產品", Build.PRODUCT)
            InfoRow("裝置", Build.DEVICE)
            InfoRow("硬體", Build.HARDWARE)
            InfoRow("Android 版本", Build.VERSION.RELEASE)
            InfoRow("SDK", Build.VERSION.SDK_INT.toString())
            InfoRow("Build ID", Build.DISPLAY)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(label, fontSize = 16.sp, fontWeight = FontWeight.Medium)
        Text(
            value,
            fontSize = 16.sp,
            fontFamily = FontFamily.Monospace
        )
    }
}

@Preview(showBackground = true)
@Composable
fun KeyCodeScreenPreview() {
    C72keycodeTheme {
        KeyCodeScreen(
            KeyInfo(
                keyCode = 66,
                keyName = "KEYCODE_ENTER",
                scanCode = 28,
                action = "DOWN",
                repeatCount = 0
            )
        )
    }
}
