package es.uva.inf5g.psm.myleague.data

import es.uva.inf5g.psm.myleague.BuildConfig
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Path

interface FootballApi {

    @GET("competitions/{code}/standings")
    suspend fun getStandings(@Path("code") code: String): StandingResponse

    @GET("teams/{id}")
    suspend fun getTeam(@Path("id") idTeam: Int): TeamDetail
}

private val authInterceptor = Interceptor { chain ->
    val request = chain.request().newBuilder()
        .addHeader("X-Auth-Token", BuildConfig.FOOTBALL_API_KEY)
        .build()
    chain.proceed(request)
}

private val client = OkHttpClient.Builder()
    .addInterceptor(authInterceptor)
    .build()

private val retrofit = Retrofit.Builder()
    .baseUrl("https://api.football-data.org/v4/")
    .client(client)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

val footballService: FootballApi = retrofit.create(FootballApi::class.java)