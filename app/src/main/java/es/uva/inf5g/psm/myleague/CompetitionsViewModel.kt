package es.uva.inf5g.psm.myleague

import androidx.lifecycle.ViewModel
import es.uva.inf5g.psm.myleague.data.FavoriteTeam
import es.uva.inf5g.psm.myleague.data.FootballRepository
import kotlinx.coroutines.flow.Flow

class CompetitionsViewModel(
    private val repository: FootballRepository = Graph.footballRepository
) : ViewModel() {

    val favorites: Flow<List<FavoriteTeam>> = repository.getFavorites()
}