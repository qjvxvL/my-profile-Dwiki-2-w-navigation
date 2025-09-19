package dev.dwikiy.learning2

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.dwikiy.learning2.ui.theme.Learning2Theme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Learning2Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}



@Serializable
object HAL1

@Serializable
object HAL2

@Serializable
object HAL3

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(navController = navController,
            startDestination = HAL1,
            modifier = modifier
        ) {
        composable<HAL1> {
            Screen1Content(navController = navController)
            }
        composable<HAL2> {
            Screen2Content(navController = navController)
        }
        composable<HAL3> {
            Screen3Content(navController = navController)
        }
    }
}

@Composable
fun Screen1Content(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Default.Person,
                contentDescription = "Profile Picture",
                modifier = Modifier.size(60.dp),
                tint = MaterialTheme.colorScheme.primary
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Name
        Text(
            text = "Dwiki Yulian",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Job Title
        Text(
            text = "Android Developer",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            
        )
       
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Halaman 1",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = { navController.navigate(HAL2) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 2")
        }

        Button(
            onClick = { navController.navigate(HAL3) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 3")
        }
    }
}

@Composable
fun ProfileInfoItem(
    icon: ImageVector,
    label: String,
    value: String
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            modifier = Modifier.size(24.dp),
            tint = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column {
            Text(
                text = label,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
            )
            Text(
                text = value,
                fontSize = 16.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

@Composable
fun Screen2Content(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),

            ) {
                Text(
                    text = "Contact Information",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                ProfileInfoItem(
                    icon = Icons.Default.Email,
                    label = "Email",
                    value = "dwikiyulian58@gmail.com"
                )

                ProfileInfoItem(
                    icon = Icons.Default.Phone,
                    label = "Phone",
                    value = "082132453037"
                )

                ProfileInfoItem(
                    icon = Icons.Default.LocationOn,
                    label = "Location",
                    value = "Malang, East Java, Indonesia"
                )
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Halaman 2",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        Button(
            onClick = { navController.navigate(HAL1) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 1")
        }

        Button(
            onClick = { navController.navigate(HAL3) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 3")
        }
    }
}

@Composable
fun Screen3Content(navController: NavHostController) {
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)

        ) {
            Text(
                text = "Ini hanyalah awal...",
                fontSize = 24.sp,
                modifier = Modifier
                    .padding(top = 32.dp)
                    .padding(bottom = 32.dp)
                    .fillMaxWidth(),

                textAlign = TextAlign.Center
            )
        }

        Text(
            text = "Halaman 3",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp),
        )

        Button(
            onClick = { navController.navigate(HAL1) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 1")
        }

        Button(
            onClick = { navController.navigate(HAL2) },
            modifier = Modifier.padding(8.dp)
        ) {
            Text("Pindah ke Halaman 2")
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {

}