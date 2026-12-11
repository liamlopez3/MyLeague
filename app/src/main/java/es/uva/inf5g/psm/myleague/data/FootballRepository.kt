package es.uva.inf5g.psm.myleague.data

import kotlinx.coroutines.flow.Flow

class FootballRepository(
    private val api: FootballApi,
    private val favoriteTeamDao: FavoriteTeamDao
) {
    suspend fun getStandings(code: String): StandingResponse = api.getStandings(code)

    suspend fun getTeam(id: Int): TeamDetail = api.getTeam(id)

    fun getFavorites(): Flow<List<FavoriteTeam>> = favoriteTeamDao.getAllFavorites()

    fun getFavorite(teamId: Int): Flow<FavoriteTeam?> = favoriteTeamDao.getFavoriteById(teamId)

    suspend fun addFavorite(team: FavoriteTeam) = favoriteTeamDao.addFavorite(team)

    suspend fun updateFavorite(team: FavoriteTeam) = favoriteTeamDao.updateFavorite(team)

    suspend fun deleteFavorite(team: FavoriteTeam) = favoriteTeamDao.deleteFavorite(team)
}