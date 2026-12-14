package es.uva.inf5g.psm.myleague

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.myleague.data.FavoriteTeam
import es.uva.inf5g.psm.myleague.data.FootballRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class CompetitionsViewModel(
    private val repository: FootballRepository = Graph.footballRepository
) : ViewModel() {

    val favorites: Flow<List<FavoriteTeam>> = repository.getFavorites()

    fun deleteFavorite(favorite: FavoriteTeam) {
        viewModelScope.launch {
            repository.deleteFavorite(favorite)
        }
    }

    fun restoreFavorite(favorite: FavoriteTeam) {
        viewModelScope.launch {
            repository.addFavorite(favorite)
        }
    }
}