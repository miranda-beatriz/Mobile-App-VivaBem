package com.example.vivabem.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.vivabem.data.TherapistRepository
import com.example.vivabem.model.Therapist
import androidx.compose.foundation.background
import androidx.compose.ui.graphics.Color
import com.example.vivabem.ui.theme.PrimaryGreen
import com.example.vivabem.ui.theme.LightGreen
import com.example.vivabem.ui.theme.AccentBlue
import com.example.vivabem.ui.theme.TextDark


// telas do app
sealed class Screen {
    object Home : Screen()
    data class Details(val therapist: Therapist) : Screen()
    data class Contact(val therapist: Therapist) : Screen()
}

// Composable raiz do app
@Composable
fun VivaBemApp() {
    // ATENÇÃO: agora usamos remember, NÃO rememberSaveable
    var currentScreen by remember { mutableStateOf<Screen>(Screen.Home) }

    Surface(color = MaterialTheme.colorScheme.background) {
        when (val screen = currentScreen) {
            is Screen.Home -> {
                HomeScreen(
                    therapists = TherapistRepository.getAll(),
                    onTherapistClick = { t ->
                        currentScreen = Screen.Details(t)
                    }
                )
            }

            is Screen.Details -> {
                TherapistDetailsScreen(
                    therapist = screen.therapist,
                    onBack = { currentScreen = Screen.Home },
                    onContactClick = { t ->
                        currentScreen = Screen.Contact(t)
                    }
                )
            }

            is Screen.Contact -> {
                ContactRequestScreen(
                    therapist = screen.therapist,
                    onBack = { currentScreen = Screen.Details(screen.therapist) }
                )
            }
        }
    }
}

// ---------- HOME (lista) ----------

@Composable
fun HomeScreen(
    therapists: List<Therapist>,
    onTherapistClick: (Therapist) -> Unit
) {
    // ESTADO DA BUSCA (precisa do remember!)
    var search by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {

        // HEADER
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(PrimaryGreen)
                .padding(16.dp)
        ) {
            Text(
                text = "VivaBem",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Cuidado e bem-estar perto de você",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.9f)
            )
        }

        // CAMPO DE BUSCA
        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            label = { Text("Buscar terapeuta ou especialidade") }
        )

        // LISTA FILTRADA
        val filtered = therapists.filter {
            it.name.contains(search, ignoreCase = true) ||
                    it.specialty.contains(search, ignoreCase = true)
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered) { therapist ->
                TherapistListItem(
                    therapist = therapist,
                    onClick = { onTherapistClick(therapist) }
                )
            }
        }
    }
}



@Composable
fun TherapistListItem(
    therapist: Therapist,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = MaterialTheme.shapes.large
    ) {
        Column(
            modifier = Modifier
                .background(LightGreen)
                .padding(16.dp)
        ) {

            Text(
                text = therapist.name,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = TextDark
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Especialidade
            Surface(
                color = AccentBlue,
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = therapist.specialty,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Black
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Cidade e distância
            val distanceText = therapist.distanceKm?.let {
                " • ${"%.1f".format(it)} km"
            } ?: ""

            Text(
                text = "${therapist.city}$distanceText",
                style = MaterialTheme.typography.bodySmall,
                color = TextDark.copy(alpha = 0.7f)
            )
        }
    }
}


// ---------- DETALHES ----------

@Composable
fun TherapistDetailsScreen(
    therapist: Therapist,
    onBack: () -> Unit,
    onContactClick: (Therapist) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(
            onClick = onBack,
            modifier = Modifier.padding(bottom = 16.dp)
        ) {
            Text("Voltar")
        }

        Text(
            text = therapist.name,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Text(
            text = therapist.specialty,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "Cidade: ${therapist.city}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = "Telefone: ${therapist.phone}",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(bottom = 24.dp)
        )

        Button(onClick = { onContactClick(therapist) }) {
            Text("Solicitar contato")
        }
    }
}

// ---------- CONTATO ----------

@Composable
fun ContactRequestScreen(
    therapist: Therapist,
    onBack: () -> Unit
) {
    var message by remember { mutableStateOf("") }
    var sent by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Button(onClick = onBack, modifier = Modifier.padding(bottom = 16.dp)) {
            Text("Voltar")
        }

        Text(
            text = "Contato para ${therapist.name}",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        OutlinedTextField(
            value = message,
            onValueChange = { message = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp),
            label = { Text("Mensagem para o profissional") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { sent = true },
            enabled = message.isNotBlank()
        ) {
            Text("Enviar solicitação")
        }

        if (sent) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Solicitação enviada! (simulação por enquanto 😉)",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
