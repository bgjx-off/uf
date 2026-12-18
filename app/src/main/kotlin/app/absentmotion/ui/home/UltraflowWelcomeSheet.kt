package app.absentmotion.ui.home

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import app.absentmotion.library.AppSettings
import app.absentmotion.platform.LocalContext

@Composable
fun UltraflowWelcomeSheet(settings: AppSettings) {
    if (settings.ultraflowWelcomeSeen) return
    val context = LocalContext.current
    Dialog(
        onDismissRequest = { /* Continue is the explicit permanent dismissal. */ },
        properties = DialogProperties(usePlatformDefaultWidth = false, dismissOnBackPress = false, dismissOnClickOutside = false),
    ) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Column(
                Modifier.fillMaxWidth().clip(RoundedCornerShape(topStart = 28.dp, topEnd = 28.dp))
                    .background(Color.White).navigationBarsPadding().padding(horizontal = 24.dp, vertical = 26.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(Modifier.fillMaxWidth(0.12f).height(5.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFD9DDE5)))
                Text("WELCOME TO ULTRAFLOW", color = Color(0xFF17243B), fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, textAlign = TextAlign.Center)
                Text("By Jxploit (Jxzyy)", color = Color(0xFF64748B), fontSize = 14.sp)
                Text("What's New?", Modifier.fillMaxWidth(), color = Color(0xFF17243B), fontSize = 17.sp, fontWeight = FontWeight.Bold)
                Text("We've fixed some bugs and errors, and changed a few things to improve your experience.", Modifier.fillMaxWidth(), color = Color(0xFF475569), fontSize = 14.sp, lineHeight = 21.sp)
                Spacer(Modifier.height(2.dp))
                Box(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFF17243B))
                        .clickable {
                            runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/UltraFlowOfficial"))) }
                        }.padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center,
                ) { Text("JOIN TG CHANNEL", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp) }
                Box(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(Color(0xFFEFF3F8))
                        .clickable { settings.ultraflowWelcomeSeen = true }.padding(vertical = 15.dp),
                    contentAlignment = Alignment.Center,
                ) { Text("CONTINUE", color = Color(0xFF17243B), fontWeight = FontWeight.Bold, fontSize = 14.sp) }
            }
        }
    }
}
