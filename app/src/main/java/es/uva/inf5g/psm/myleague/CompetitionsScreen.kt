package es.uva.inf5g.psm.myleague

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import es.uva.inf5g.psm.myleague.data.FavoriteTeam
import es.uva.inf5g.psm.myleague.data.LeagueOption
import es.uva.inf5g.psm.myleague.data.availableLeagues

@Composable
fun CompetitionsScreen(
    onCompetitionClick: (String) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    viewModel: CompetitionsViewModel = viewModel()
) {
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())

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
            if (favorites.isNotEmpty()) {
                item {
                    Text(
                        text = "Mis favoritos",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
                items(favorites, key = { favorite -> "fav_${favorite.teamId}" }) { favorite ->
                    FavoriteCard(favorite = favorite) {
                        onFavoriteClick(favorite.teamId)
                    }
                }
            }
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
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CrestImage(
                url = league.emblem,
                contentDescription = null,
                size = 40.dp
            )
            Column(modifier = Modifier.padding(start = 12.dp)) {
                Text(text = league.name, fontWeight = FontWeight.Bold)
                Text(text = league.code, style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

@Composable
fun FavoriteCard(
    favorite: FavoriteTeam,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CrestImage(
                url = favorite.crest,
                contentDescription = "Escudo de ${favorite.name}",
                size = 56.dp,
                modifier = Modifier.padding(end = 12.dp)
            )
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(start = 12.dp)
            ) {
                Text(text = favorite.name, fontWeight = FontWeight.Bold)
                if (favorite.note.isNotBlank()) {
                    Text(
                        text = favorite.note,
                        style = MaterialTheme.typography.bodySmall,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}