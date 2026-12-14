package es.uva.inf5g.psm.myleague

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.SwipeToDismissBox
import androidx.compose.material3.SwipeToDismissBoxValue
import androidx.compose.material3.Text
import androidx.compose.material3.rememberSwipeToDismissBoxState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import es.uva.inf5g.psm.myleague.data.FavoriteTeam
import es.uva.inf5g.psm.myleague.data.LeagueOption
import es.uva.inf5g.psm.myleague.data.availableLeagues
import kotlinx.coroutines.launch

@Composable
fun CompetitionsScreen(
    onCompetitionClick: (String) -> Unit,
    onFavoriteClick: (Int) -> Unit,
    viewModel: CompetitionsViewModel = viewModel()
) {
    val favorites by viewModel.favorites.collectAsState(initial = emptyList())
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    Scaffold(
        topBar = { LeagueTopBar(title = "Competiciones") },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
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
                    val dismissState = rememberSwipeToDismissBoxState(
                        positionalThreshold = { distance ->
                            distance * 0.25f
                        }
                    )

                    SwipeToDismissBox(
                        state = dismissState,
                        enableDismissFromStartToEnd = false,
                        enableDismissFromEndToStart = true,
                        backgroundContent = { DeleteBackground() },
                        onDismiss = { direction ->
                            if (direction == SwipeToDismissBoxValue.EndToStart) {
                                scope.launch {
                                    dismissState.snapTo(SwipeToDismissBoxValue.Settled)
                                    viewModel.deleteFavorite(favorite)

                                    snackbarHostState.currentSnackbarData?.dismiss()
                                    val result = snackbarHostState.showSnackbar(
                                        message = "${favorite.shortName} eliminado de favoritos",
                                        actionLabel = "Deshacer",
                                        duration = SnackbarDuration.Short
                                    )
                                    if (result == SnackbarResult.ActionPerformed) {
                                        viewModel.restoreFavorite(favorite)
                                    }
                                }
                            }
                        }
                    ) {
                        FavoriteCard(favorite = favorite) {
                            onFavoriteClick(favorite.teamId)
                        }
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

@Composable
fun DeleteBackground() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .clip(CardDefaults.shape)
            .background(Color.Red)
            .padding(horizontal = 20.dp),
        contentAlignment = Alignment.CenterEnd
    ) {
        Icon(
            imageVector = Icons.Filled.Delete,
            contentDescription = "Quitar de favoritos",
            tint = Color.White
        )
    }
}