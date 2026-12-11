package es.uva.inf5g.psm.myleague.data

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_teams")
data class FavoriteTeam(
    @PrimaryKey
    @ColumnInfo(name = "team_id")
    val teamId: Int,

    @ColumnInfo(name = "name")
    val name: String = "",

    @ColumnInfo(name = "short_name")
    val shortName: String = "",

    @ColumnInfo(name = "crest")
    val crest: String = "",

    @ColumnInfo(name = "note")
    val note: String = ""
)