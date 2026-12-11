package es.uva.inf5g.psm.myleague

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import es.uva.inf5g.psm.myleague.data.TableRow

@Composable
fun StandingsScreen(
    code: String,
    onTeamClick: (Int) -> Unit,
    onBack: () -> Unit,
    viewModel: StandingsViewModel = viewModel()
) {
    LaunchedEffect(code) {
        viewModel.loadStandings(code)
    }

    Scaffold(
        topBar = {
            LeagueTopBar(
                title = viewModel.leagueName.ifEmpty { "Clasificación" },
                onBack = onBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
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
                        Button(onClick = { viewModel.loadStandings(code) }) {
                            Text("Reintentar")
                        }
                    }
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 12.dp)
                    ) {
                        item { StandingsHeader() }
                        items(viewModel.table, key = { row -> row.team.id }) { row ->
                            StandingRow(row = row) {
                                onTeamClick(row.team.id)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StandingsHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text("#", modifier = Modifier.width(28.dp), fontWeight = FontWeight.Bold)
        Text("Equipo", modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        Text("PJ", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
        Text("DG", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
        Text("Pts", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
    }
    HorizontalDivider()
}

@Composable
fun StandingRow(
    row: TableRow,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "${row.position}",
            modifier = Modifier.width(28.dp)
        )
        CrestImage(
            url = row.team.crest,
            contentDescription = null,
            modifier = Modifier.padding(end = 8.dp)
        )
        Text(
            text = row.team.shortName,
            modifier = Modifier.weight(1f),
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text("${row.playedGames}", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center)
        Text("${row.goalDifference}", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center)
        Text("${row.points}", modifier = Modifier.width(36.dp), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold)
    }
    HorizontalDivider()
}