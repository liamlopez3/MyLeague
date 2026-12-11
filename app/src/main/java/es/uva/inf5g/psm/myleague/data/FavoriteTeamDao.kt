package es.uva.inf5g.psm.myleague.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class FavoriteTeamDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun addFavorite(team: FavoriteTeam)

    @Query("SELECT * FROM favorite_teams ORDER BY name")
    abstract fun getAllFavorites(): Flow<List<FavoriteTeam>>

    @Query("SELECT * FROM favorite_teams WHERE team_id = :teamId")
    abstract fun getFavoriteById(teamId: Int): Flow<FavoriteTeam?>

    @Update
    abstract suspend fun updateFavorite(team: FavoriteTeam)

    @Delete
    abstract suspend fun deleteFavorite(team: FavoriteTeam)
}