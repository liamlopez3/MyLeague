package es.uva.inf5g.psm.myleague

import android.content.Context
import androidx.room.Room
import es.uva.inf5g.psm.myleague.data.FootballRepository
import es.uva.inf5g.psm.myleague.data.MyLeagueDatabase
import es.uva.inf5g.psm.myleague.data.footballService

object Graph {
    lateinit var database: MyLeagueDatabase

    val footballRepository by lazy {
        FootballRepository(
            api = footballService,
            favoriteTeamDao = database.favoriteTeamDao()
        )
    }

    fun provide(context: Context) {
        database = Room.databaseBuilder(
            context,
            MyLeagueDatabase::class.java,
            "myleague.db"
        ).build()
    }
}