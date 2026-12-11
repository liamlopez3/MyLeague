package es.uva.inf5g.psm.myleague.data

data class StandingResponse(
    val competition: Competition,
    val standings: List<Standing>
)

data class Competition(
    val name: String,
    val code: String,
    val emblem: String
)

data class Standing(
    val type: String,
    val table: List<TableRow>
)

data class TableRow(
    val position: Int,
    val team: Team,
    val playedGames: Int,
    val won: Int,
    val draw: Int,
    val lost: Int,
    val points: Int,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val goalDifference: Int
)

data class Team(
    val id: Int,
    val name: String,
    val shortName: String,
    val crest: String
)

data class TeamDetail(
    val id: Int,
    val name: String,
    val shortName: String,
    val crest: String,
    val founded: Int?,
    val venue: String?,
    val clubColors: String?,
    val website: String?,
    val coach: Coach?,
    val squad: List<Player>
)

data class Coach(
    val name: String
)

data class Player(
    val id: Int,
    val name: String,
    val position: String?,
    val nationality: String?
)

data class LeagueOption(
    val code: String,
    val name: String
)

val availableLeagues = listOf(
    LeagueOption("PD","LaLiga"),
    LeagueOption("PL", "Premier League"),
    LeagueOption("SA", "Serie A"),
    LeagueOption("BL1", "Bundesliga"),
    LeagueOption("FL1", "Ligue 1")
)