package es.uva.inf5g.psm.myleague

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.myleague.data.FavoriteTeam
import es.uva.inf5g.psm.myleague.data.FootballRepository
import es.uva.inf5g.psm.myleague.data.TeamDetail
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class TeamViewModel(
    private val repository: FootballRepository = Graph.footballRepository
) : ViewModel() {

    var team by mutableStateOf<TeamDetail?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var noteText by mutableStateOf("")
        private set

    private var loadedId: Int? = null

    fun loadTeam(id: Int) {
        if (id == loadedId) return

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                team = repository.getTeam(id)
                loadedId = id
            } catch (e: Exception) {
                errorMessage = "No se pudo cargar el equipo"
                Log.e("TeamViewModel","Error loading team $id",e)
            } finally {
                isLoading = false
            }
        }
    }

    fun onNoteChanged(newNote: String) {
        noteText = newNote
    }

    fun getFavorite(teamId: Int): Flow<FavoriteTeam?> = repository.getFavorite(teamId)

    fun toggleFavorite(currentFavorite: FavoriteTeam?) {
        val currentTeam = team ?: return

        viewModelScope.launch {
            if (currentFavorite == null) {
                repository.addFavorite(
                    FavoriteTeam(
                        teamId = currentTeam.id,
                        name = currentTeam.name,
                        shortName = currentTeam.shortName,
                        crest = currentTeam.crest
                    )
                )
            } else {
                repository.deleteFavorite(currentFavorite)
            }
        }
    }

    fun saveNote(currentFavorite: FavoriteTeam) {
        viewModelScope.launch {
            repository.updateFavorite(currentFavorite.copy(note = noteText.trim()))
        }
    }

}