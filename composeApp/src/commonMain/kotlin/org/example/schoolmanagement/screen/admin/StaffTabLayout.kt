package org.example.schoolmanagement.screen.admin

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.core.screen.Screen
import org.jetbrains.compose.resources.painterResource
import schoolmanagement.composeapp.generated.resources.Res
import schoolmanagement.composeapp.generated.resources.profile_image

data class StaffTabLayout(val screenType: String) : Screen {
    @Composable
    override fun Content() {
        when (screenType) {
            "teacher" -> {
                Column(modifier = Modifier.padding(top = 30.dp)) {
                    showData("Shubham Chauhan", "Maths", listOf("9th", "10th", "11th"), "8571056426", "pri@gmail.com")
                    showData("Priya Sharma", "Science", listOf("6th", "7th"), "9876543210", "priya@gmail.com")
                }
            }
            "transport" -> {
                Column(modifier = Modifier.padding(top = 30.dp)) {
                    showData("Ramesh Kumar", "Bus Driver", listOf("Bus 12"), "9998887776", "ramesh@school.com")
                }
            }
            "other" -> {
                Column(modifier = Modifier.padding(top = 30.dp)) {
                    showData("Meena Gupta", "Librarian", listOf("Library"), "8765432109", "meena@school.com")
                }
            }
        }
    }
}

// ---------------- Common Staff Card ----------------
@Composable
fun showData(
    name: String,
    subject: String,
    classes: List<String>,
    phone: String,
    email: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row (modifier = Modifier.padding(12.dp)){
            Image(
                painter = painterResource(Res.drawable.profile_image),
                contentDescription = null, modifier = Modifier.size(70.dp))
            Column(modifier = Modifier.padding(start =  12.dp)) {
                Text(name, color = Color.Black, style = MaterialTheme.typography.titleMedium)
                Text(subject, color = Color.DarkGray, modifier = Modifier.padding(top = 4.dp))

                Row(modifier = Modifier.padding(top = 6.dp)) {
                    Text("Classes:", color = Color.Black)
                    Spacer(modifier = Modifier.width(6.dp))
                    classes.forEach { cls ->
                        Card(
                            modifier = Modifier.padding(end = 6.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF0F0F0)),
                            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                        ) {
                            Text(
                                text = cls,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                color = Color.Black,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }

                Text(phone, color = Color.Black, modifier = Modifier.padding(top = 6.dp))
                Text(email, color = Color.Black, modifier = Modifier.padding(top = 2.dp))
            }

        }
    }
}