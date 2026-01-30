import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileCard() {
  Card(
    modifier = Modifier.width(380.dp).padding(16.dp),
    shape = RoundedCornerShape(24.dp),
    colors = CardDefaults.cardColors(containerColor = DarkSurface),
    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
  ) {
    Column(
      modifier = Modifier.fillMaxWidth().padding(32.dp),
      horizontalAlignment = Alignment.CenterHorizontally
    ) {
      // Avatar
      Box(
        modifier = Modifier.size(96.dp).clip(CircleShape).background(Purple40),
        contentAlignment = Alignment.Center
      ) {
        Text("AJ", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Color.White)
      }
      Spacer(modifier = Modifier.height(16.dp))
      Text("Alex Johnson", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color.White)
      Spacer(modifier = Modifier.height(4.dp))
      Text("Kotlin Developer", fontSize = 15.sp, color = PurpleGrey80)
      Spacer(modifier = Modifier.height(20.dp))
      Divider(color = PurpleGrey40.copy(alpha = 0.3f))
      Spacer(modifier = Modifier.height(20.dp))

      // Stats
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
      ) {
        StatItem("128", "Posts")
        StatItem("14k", "Followers")
        StatItem("920", "Following")
      }
      Spacer(modifier = Modifier.height(20.dp))

      // Bio
      Text(
        text = "Building beautiful desktop apps with Compose. Passionate about clean code and great UI.",
        fontSize = 14.sp,
        color = PurpleGrey80,
        textAlign = TextAlign.Center,
        lineHeight = 22.sp
      )
      Spacer(modifier = Modifier.height(24.dp))

      // Follow button
      Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth().height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Purple40)
      ) {
        Text("Follow", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
      }
    }
  }
}
