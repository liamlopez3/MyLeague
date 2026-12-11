package es.uva.inf5g.psm.myleague

import android.app.Application

class MyLeagueApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Graph.provide(this)
    }
}