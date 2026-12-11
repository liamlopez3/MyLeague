package es.uva.inf5g.psm.myleague

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import es.uva.inf5g.psm.myleague.data.LeagueOption
import es.uva.inf5g.psm.myleague.data.availableLeagues

@Composable
fun CompetitionsScreen(onCompetitionClick: (String) -> Unit) {
    Scaffold(
        topBar = { LeagueTopBar(title = "Competiciones") }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text(
                    text = "Elige una liga",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            items(availableLeagues, key = { league -> league.code }) { league ->
                LeagueCard(league = league) {
                    onCompetitionClick(league.code)
                }
            }
        }
    }
}

@Composable
fun LeagueCard(
    league: LeagueOption,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = league.name, fontWeight = FontWeight.Bold)
            Text(text = league.code, style = MaterialTheme.typography.bodySmall)
        }
    }
}