# MyLeague ⚽

Android app to explore the top European football leagues: live standings, team details with their squad, and your own list of favourite clubs with a personal note.

Final project for **Plataformas Software Móviles (PSM)**, Ingeniería Informática, Universidad de Valladolid (Segovia).

## Screenshots

| Competitions | Standings | Team details |
|---|---|---|
| ![Competitions](screenshots/competitions.png) | ![Standings](screenshots/standings.png) | ![Team details](screenshots/team.png) |

## Features

- [x] **Competitions screen** with the five main leagues (LaLiga, Premier League, Serie A, Bundesliga and Ligue 1) and their emblems
- [x] **Standings screen** with live data from the API: position, crest, matches played, goal difference and points
- [x] **Team details screen** with crest, founding year, stadium, club colours, coach and full squad
- [x] **Favourite teams**: mark any team with a star and it is saved on the device (Room database)
- [x] **Personal note** for each favourite team, which can be edited and saved
- [x] **"My favourites" section** on the main screen, available even without an internet connection
- [x] Loading indicator and error message with a **Retry** button when there is no connection
- [x] Club colours and player positions translated into Spanish

## Architecture

The app follows the **MVVM** pattern with a single Repository that combines two data sources:

```
football-data.org API ──► FootballApi (Retrofit) ──┐
                                                   ├──► FootballRepository ──► ViewModels ──► Compose screens
Room database ─────────► FavoriteTeamDao ──────────┘
```

- **Screens** only draw the state they receive and report user actions through lambdas.
- **ViewModels** (`CompetitionsViewModel`, `StandingsViewModel`, `TeamViewModel`) hold the UI state and call the Repository.
- **FootballRepository** is the only class that knows where the data comes from: the API (standings and teams) or Room (favourites).
- **Graph** creates the database and the Repository once, when the app starts (`MyLeagueApp`).

## Project structure

```
app/src/main/java/es/uva/inf5g/psm/myleague/
├── data/
│   ├── FootballApi.kt          # Retrofit interface and client (adds the API token)
│   ├── Models.kt               # API data classes and available leagues
│   ├── FavoriteTeam.kt         # Room entity (favorite_teams table)
│   ├── FavoriteTeamDao.kt      # Room queries
│   ├── MyLeagueDatabase.kt     # Room database
│   └── FootballRepository.kt   # Single source of data for the app
├── MainActivity.kt             # Navigation graph (NavHost)
├── MyLeagueApp.kt              # Application class: database and image loader setup
├── Graph.kt                    # Creates the database and the Repository
├── CompetitionsScreen.kt       # + CompetitionsViewModel.kt
├── StandingsScreen.kt          # + StandingsViewModel.kt
├── TeamScreen.kt               # + TeamViewModel.kt
├── CrestImage.kt               # Reusable composable for crests and emblems
├── TopBar.kt                   # Top app bar with back button
└── Translations.kt             # Spanish translations for colours and positions
```

## Navigation

| Route | Screen |
|---|---|
| `competitions` | Competitions and favourite teams |
| `standings/{code}` | Standings of a league (e.g. `PD`, `PL`) |
| `team/{teamId}` | Details of a team (e.g. `86`) |

## Tech stack

- Kotlin + Jetpack Compose (Material 3)
- MVVM architecture with a Repository
- Navigation Compose
- Retrofit + Gson for the REST API, with an OkHttp interceptor for authentication
- Room for local storage, with `Flow` so the UI updates automatically
- Coil for loading crests and emblems (including SVG images)

## API

Data comes from [football-data.org](https://www.football-data.org/) (free plan, v4).

| Endpoint | Used for |
|---|---|
| `GET competitions/{code}/standings` | League standings |
| `GET teams/{id}` | Team details and squad |

Football data provided by the Football-Data.org API.

## Setup

The API token is **not** included in this repository. To run the app:

1. Create a free account at [football-data.org](https://www.football-data.org/client/register) and get your API token by email.
2. Open the project in Android Studio.
3. Add this line to the `local.properties` file in the project root (this file is not uploaded to GitHub):

   ```
   FOOTBALL_API_KEY=your_token_here
   ```

4. Sync Gradle and run the app.

## Author

**Liam López** · [liamlopez3](https://github.com/liamlopez3)
