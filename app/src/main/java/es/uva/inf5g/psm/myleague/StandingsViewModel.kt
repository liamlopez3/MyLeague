package es.uva.inf5g.psm.myleague

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import es.uva.inf5g.psm.myleague.data.FootballRepository
import es.uva.inf5g.psm.myleague.data.TableRow
import kotlinx.coroutines.launch

class StandingsViewModel(
    private val repository: FootballRepository = Graph.footballRepository
) : ViewModel() {

    var leagueName by mutableStateOf("")
        private set
    var table by mutableStateOf<List<TableRow>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    private var loadedCode: String? = null

    fun loadStandings(code: String) {
        if (code == loadedCode && table.isNotEmpty()) return

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                val response = repository.getStandings(code)
                leagueName = response.competition.name
                table = response.standings.firstOrNull { it.type == "TOTAL" }?.table ?: emptyList()
                loadedCode = code
            } catch (e: Exception) {
                errorMessage = "No se pudo cargar la clasificación"
            } finally {
                isLoading = false
            }
        }
    }
}