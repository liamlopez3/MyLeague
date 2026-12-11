package es.uva.inf5g.psm.myleague.data

class FootballRepository(
    private val api: FootballApi
) {
    suspend fun getStandings(code: String): StandingResponse = api.getStandings(code)

    suspend fun getTeam(id: Int): TeamDetail = api.getTeam(id)
}