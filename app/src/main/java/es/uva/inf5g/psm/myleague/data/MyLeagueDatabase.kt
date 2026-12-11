package es.uva.inf5g.psm.myleague.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [FavoriteTeam::class],
    version = 1,
    exportSchema = false
)
abstract class MyLeagueDatabase : RoomDatabase() {
    abstract fun favoriteTeamDao(): FavoriteTeamDao
}