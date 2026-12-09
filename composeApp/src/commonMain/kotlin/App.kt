import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

@Composable
fun App() {
    MaterialTheme(
        colorScheme = lightColorScheme() // إجبار الوضع الفاتح
    ) {
        var minText by remember { mutableStateOf("1") }
        var maxText by remember { mutableStateOf("100") }
        var result by remember { mutableStateOf<Int?>(null) }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = Color.White // خلفية بيضاء
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "🎲 الرقم العشوائي",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black // نص أسود
                )

                Spacer(Modifier.height(32.dp))

                OutlinedTextField(
                    value = minText,
                    onValueChange = { minText = it.filter { c -> c.isDigit() } },
                    label = { Text("الحد الأدنى") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = maxText,
                    onValueChange = { maxText = it.filter { c -> c.isDigit() } },
                    label = { Text("الحد الأعلى") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(32.dp))

                result?.let {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFE0E0E0)) // خلفية رمادية فاتحة للبطاقة
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(32.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = it.toString(),
                                fontSize = 72.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.Black // نص أسود
                            )
                        }
                    }
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        val min = minText.toIntOrNull() ?: 1
                        val max = maxText.toIntOrNull() ?: 100
                        if (min <= max) {
                            result = if (min == max) min else Random.nextInt(min, max + 1)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp)
                ) {
                    Text("اختر رقماً عشوائياً", fontSize = 18.sp)
                }
            }
        }
    }
}
