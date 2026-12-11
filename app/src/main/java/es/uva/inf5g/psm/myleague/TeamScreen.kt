package es.uva.inf5g.psm.myleague

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import es.uva.inf5g.psm.myleague.data.Player
import es.uva.inf5g.psm.myleague.data.TeamDetail

@Composable
fun TeamScreen(
    teamId: Int,
    onBack: () -> Unit,
    viewModel: TeamViewModel = viewModel()
) {
    LaunchedEffect(teamId) {
        viewModel.loadTeam(teamId)
    }

    val context = LocalContext.current
    val favoriteFlow = remember(teamId) { viewModel.getFavorite(teamId) }
    val favorite by favoriteFlow.collectAsState(initial = null)

    LaunchedEffect(favorite?.note) {
        viewModel.onNoteChanged(favorite?.note ?: "")
    }

    Scaffold(
        topBar = {
            LeagueTopBar(
                title = viewModel.team?.shortName ?: "Equipo",
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val team = viewModel.team
            when {
                viewModel.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                viewModel.errorMessage != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(text = viewModel.errorMessage ?: "")
                        Button(onClick = { viewModel.loadTeam(teamId) }) {
                            Text("Reintentar")
                        }
                    }
                }
                team != null -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            TeamInfoCard(
                                team = team,
                                isFavorite = favorite != null,
                                onToggleFavorite = { viewModel.toggleFavorite(favorite) }
                            )
                        }

                        val currentFavorite = favorite
                        if (currentFavorite != null) {
                            item {
                                NoteCard(
                                    note = viewModel.noteText,
                                    onNoteChanged = { viewModel.onNoteChanged(it) },
                                    onSave = {
                                        viewModel.saveNote(currentFavorite)
                                        Toast.makeText(context, "Nota guardada", Toast.LENGTH_SHORT).show()
                                    }
                                )
                            }
                        }
                        item {
                            Text(
                                text = "Plantilla (${team.squad.size})",
                                style = MaterialTheme.typography.titleMedium,
                                modifier = Modifier.padding(top = 8.dp)
                            )
                        }
                        items(team.squad, key = { player -> player.id }) { player ->
                            PlayerRow(player = player)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun TeamInfoCard(
    team: TeamDetail,
    isFavorite: Boolean,
    onToggleFavorite: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CrestImage(
                    url = team.crest,
                    contentDescription = "Escudo de ${team.name}",
                    size = 56.dp,
                    modifier = Modifier.padding(end = 12.dp)
                )
                Text(
                    text = team.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                IconButton(onClick = onToggleFavorite) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = if (isFavorite) "Quitar de favoritos" else "Añadir a favoritos",
                        tint = if (isFavorite) Color(0xFFFFC107) else Color.Gray
                    )
                }
            }
            InfoLine(label = "Fundado", value = team.founded?.toString())
            InfoLine(label = "Estadio", value = team.venue)
            InfoLine(label = "Colores", value = team.clubColors?.let { translateColors(it) })
            InfoLine(label = "Entrenador", value = team.coach?.name)
        }
    }
}

@Composable
fun InfoLine(label: String, value: String?) {
    if (!value.isNullOrBlank()) {
        Text(text = "$label: $value")
    }
}

@Composable
fun PlayerRow(player: Player) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = player.name, fontWeight = FontWeight.Medium)
            Text(
                text = player.position?.let { translatePositions(it) } ?: "—",
                style = MaterialTheme.typography.bodySmall
            )
        }
        Text(text = player.nationality ?: "")
    }
    HorizontalDivider()
}

@Composable
fun NoteCard(
    note: String,
    onNoteChanged: (String) -> Unit,
    onSave: () -> Unit
) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "Mi nota", style = MaterialTheme.typography.titleMedium)
            OutlinedTextField(
                value = note,
                onValueChange = onNoteChanged,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Escribe algo sobre este equipo") }
            )
            Button(
                onClick = onSave,
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Guardar nota")
            }
        }
    }
}