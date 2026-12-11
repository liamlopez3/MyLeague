package es.uva.inf5g.psm.myleague

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import es.uva.inf5g.psm.myleague.ui.theme.MyLeagueTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LaunchedEffect(Unit) {
                try {
                    val standings = footballService.getStandings("PD")
                    Log.d("API_TEST", "League: ${standings.competition.name}, teams: ${standings.standings[0].table.size}")

                    val team = footballService.getTeam(86)
                    Log.d("API_TEST", "Team: ${team.name}, players: ${team.squad.size}, coach: ${team.coach?.name}")
                } catch (e: Exception) {
                    Log.e("API_TEST", "Error: ${e.message}")
                }
            }

            MyLeagueTheme {
                    MyApp()
            }
        }
    }
}

@Composable
fun MyApp() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "competitions"
    ) {
        composable("competitions") {
            CompetitionsScreen(
                onCompetitionClick = { code ->
                    navController.navigate("standings/$code")
                }
            )
        }
        composable("standings/{code}") {
            StandingsScreen(
                onBack = { navController.popBackStack() },
                onTeamClick = { teamId ->
                    navController.navigate("team/$teamId")
                },
                code = it.arguments?.getString("code") ?: ""
            )
        }
        composable("team/{teamId}") {
            val teamId = it.arguments?.getString("teamId")?.toIntOrNull() ?: 0
            TeamScreen(
                teamId = teamId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
