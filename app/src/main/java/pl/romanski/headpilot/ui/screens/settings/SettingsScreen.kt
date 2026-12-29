package pl.romanski.headpilot.ui.screens.settings

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedSecureTextField
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import pl.romanski.headpilot.R

@Composable
fun SettingsScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF0D1117))
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(48.dp))

        SettingsHeader()

        Spacer(Modifier.height(32.dp))

        ServerConfigForm()
    }
}

@Composable
private fun SettingsHeader() {
    Image(
        painter = painterResource(R.drawable.headpilot_logo),
        contentDescription = "HeadPilot logo",
        modifier = Modifier.size(120.dp)
    )

    Text(
        text = "HeadPilot",
        modifier = Modifier.padding(top = 12.dp),
        fontSize = 28.sp,
        color = Color.White,
        fontWeight = FontWeight.Bold
    )

    Text(
        text = "Your network. Under control.",
        modifier = Modifier.padding(top = 8.dp),
        textAlign = TextAlign.Center,
        fontSize = 16.sp,
        color = Color(0xFF4ADEB5)
    )
}

@Composable
private fun ServerConfigForm() {
    val host = rememberTextFieldState()
    val port = rememberTextFieldState("443")
    val apiKey = rememberTextFieldState()

    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            state = host,
            shape = RoundedCornerShape(12.dp),
            lineLimits = TextFieldLineLimits.SingleLine,
            label = { Text("Server address") },
            placeholder = { Text("headscale.example.com") }
        )

        OutlinedTextField(
            modifier = Modifier.fillMaxWidth(),
            state = port,
            shape = RoundedCornerShape(12.dp),
            lineLimits = TextFieldLineLimits.SingleLine,
            label = { Text("Port") }
        )

        OutlinedSecureTextField(
            modifier = Modifier.fillMaxWidth(),
            state = apiKey,
            shape = RoundedCornerShape(12.dp),
            label = { Text("API key") }
        )

        Button(
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF4ADEB5),
                contentColor = Color(0xFF0D1117)
            ),
            onClick = {
                // TODO: Validate connection
            }
        ) {
            Text("Connect to server")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingsScreenPreview() {
    SettingsScreen()
}