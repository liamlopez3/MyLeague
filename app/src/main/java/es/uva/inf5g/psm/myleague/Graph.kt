package es.uva.inf5g.psm.myleague

import es.uva.inf5g.psm.myleague.data.FootballRepository
import es.uva.inf5g.psm.myleague.data.footballService

object Graph {
    val footballRepository by lazy {
        FootballRepository(api = footballService)
    }
}