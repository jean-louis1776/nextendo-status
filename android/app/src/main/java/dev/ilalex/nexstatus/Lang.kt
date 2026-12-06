package dev.ilalex.nexstatus

import java.util.Locale

enum class MainTab { Games, Account }

data class LangOption(val id: String, val label: String)

val langOptions = listOf(
    LangOption("de", "Deutsch"),
    LangOption("en-GB", "English (UK)"),
    LangOption("en-US", "English (US)"),
    LangOption("es", "Español"),
    LangOption("es-419", "Español (Latinoamérica)"),
    LangOption("fr", "Français"),
    LangOption("fr-CA", "Français (Canada)"),
    LangOption("it", "Italiano"),
    LangOption("nl", "Nederlands"),
    LangOption("pt", "Português"),
    LangOption("pt-BR", "Português (Brasil)"),
    LangOption("ru", "Русский"),
    LangOption("ja", "日本語"),
    LangOption("ko", "한국어"),
    LangOption("zh-CN", "简体中文"),
    LangOption("zh-TW", "繁體中文"),
)

data class Copy(
    val online: String,
    val empty: String,
    val offline: String,
    val noStatus: String,
    val serversTitle: String,
    val offlineShort: String,
    val searchingServers: String,
    val gamesWithPlayers: (Int, String) -> String,
    val playersWord: (Int) -> String,
    val gamesWord: (Int) -> String,
    val lobbies: (Int) -> String,
    val players: (Int) -> String,
    val lobbyTitle: (Int) -> String,
    val lobbyLabel: (Int) -> String,
    val lobbyState: (String) -> String,
    val markYou: String,
    val markFriend: String,
    val playersOnlineNote: (Int) -> String,
    val listUnavailable: String,
    val loadLobbiesFailed: String,
    val nobodyHere: String,
    val roomsUnavailable: String,
    val onlineNotInRoom: String,
    val loadListFailed: String,
    val signIn: String,
    val signOut: String,
    val waitingBrowser: String,
    val signInFailed: String,
    val signInOpenFailed: String,
    val signInTimedOut: String,
    val profilePartial: String,
    val signInToSee: String,
    val aboutGame: String,
    val aboutApp: String,
    val application: String,
    val version: String,
    val author: String,
    val language: String,
    val choose: String,
    val developer: String = "Developer",
    val publisher: String = "Publisher",
    val genre: String = "Genre",
    val released: String = "Release date",
    val system: String,
    val gamesTab: String,
    val accountTab: String,
    val noDescription: String,
    val loadingGameInfo: String,
    val gameInfoFailed: String,
    val account: String,
    val close: String,
    val updateTitle: String,
    val updateBody: (String) -> String,
    val updateNow: String,
    val updateLater: String,
    val updateDownloading: String,
    val updateFailed: String,
    val updateRetry: String,
    val myGameHistory: String,
    val allMyGames: String,
    val gameHistory: String,
    val historyEmpty: String,
    val historyFailed: String,
    val loadingHistory: String,
    val gamesTotal: String = "Games",
    val timePlayed: String = "Played",
    val playHours: (Long) -> String,
    val music: String,
    val musicOn: String,
    val musicOff: String,
)

fun systemCode(): String {
    val locale = Locale.getDefault()
    val lang = locale.language.lowercase()
    val country = locale.country.uppercase()
    return when {
        lang == "zh" && (country == "TW" || country == "HK" || country == "MO" || locale.script == "Hant") -> "zh-TW"
        lang == "zh" -> "zh-CN"
        lang == "pt" && country == "BR" -> "pt-BR"
        lang == "pt" -> "pt"
        lang == "es" && country.isNotEmpty() && country != "ES" -> "es-419"
        lang == "es" -> "es"
        lang == "fr" && country == "CA" -> "fr-CA"
        lang == "fr" -> "fr"
        lang == "en" && country in setOf("GB", "AU", "NZ", "IE") -> "en-GB"
        lang == "en" -> "en-US"
        lang == "de" || lang == "it" || lang == "nl" || lang == "ru" || lang == "ja" || lang == "ko" -> lang
        else -> "en-US"
    }
}

fun resolveCode(saved: String): String {
    val id = when (saved) {
        "", "system" -> systemCode()
        "en" -> "en-US"
        else -> saved
    }
    return if (langOptions.any { it.id == id } || id == "en-US") id else "en-US"
}

fun apiLang(saved: String): String {
    val code = resolveCode(saved)
    return when (code) {
        "zh-CN", "zh-TW" -> "zh"
        "pt-BR" -> "pt"
        "es-419" -> "es"
        "fr-CA" -> "fr"
        "en-GB", "en-US" -> "en"
        else -> code.substringBefore('-')
    }
}

fun copyFor(saved: String): Copy {
    return when (resolveCode(saved)) {
        "ru" -> copyRu()
        "fr" -> copyFr()
        "fr-CA" -> copyFrCa()
        "de" -> copyDe()
        "it" -> copyIt()
        "es" -> copyEs()
        "es-419" -> copyEs419()
        "nl" -> copyNl()
        "pt" -> copyPt()
        "pt-BR" -> copyPtBr()
        "ja" -> copyJa()
        "ko" -> copyKo()
        "zh-CN" -> copyZhCn()
        "zh-TW" -> copyZhTw()
        "en-GB" -> copyEn("en-GB")
        else -> copyEn("en-US")
    }
}

private fun copyRu(): Copy {
        return Copy(
            online = "онлайн",
            empty = "Пусто",
            offline = "Не в сети",
            noStatus = "Нет статуса",
            serversTitle = "Серверов",
            offlineShort = "Оффлайн",
            searchingServers = "Ищем серверы",
            gamesWithPlayers = { n, word -> "$n $word с игроками" },
            playersWord = ::playersWordRu,
            gamesWord = ::gamesWordRu,
            lobbies = { n -> "Лобби ($n)" },
            players = { n -> "Игроки ($n)" },
            lobbyTitle = { n -> "Лобби $n" },
            lobbyLabel = { n -> "Лобби $n" },
            lobbyState = ::lobbyStateRu,
            markYou = "Вы",
            markFriend = "Друг",
            playersOnlineNote = { n -> "$n ${playersWordRu(n)} онлайн." },
            listUnavailable = "Список игроков и лобби временно недоступен.",
            loadLobbiesFailed = "Не удалось загрузить лобби.",
            nobodyHere = "Сейчас никого нет.",
            roomsUnavailable = "Игроки онлайн. Комнаты временно недоступны.",
            onlineNotInRoom = "Эти игроки онлайн, но ещё не в комнате.",
            loadListFailed = "Не удалось загрузить список.",
            signIn = "Войти",
            signOut = "Выйти",
            waitingBrowser = "Ждём браузер…",
            signInFailed = "Не удалось войти",
            signInOpenFailed = "Не удалось открыть вход",
            signInTimedOut = "Время входа истекло",
            profilePartial = "Вход есть, профиль не загрузился.",
            signInToSee = "Войдите, чтобы увидеть лобби и игроков.",
            aboutGame = "Об игре",
            aboutApp = "О приложении",
            application = "Приложение",
            version = "Версия",
            author = "Автор",
            language = "Язык",
            choose = "Выбрать…",
            developer = "Разработчик",
            publisher = "Издатель",
            genre = "Жанр",
            released = "Дата выхода",
            system = "Системный язык",
            gamesTab = "Игры",
            accountTab = "Аккаунт",
            noDescription = "Описание недоступно.",
            loadingGameInfo = "Загружаем описание…",
            gameInfoFailed = "Не удалось загрузить описание.",
            account = "Аккаунт",
            close = "Закрыть",
            updateTitle = "Доступно обновление",
            updateBody = { "NexStatus $it" },
            updateNow = "Обновить",
            updateLater = "Позже",
            updateDownloading = "Загрузка…",
            updateFailed = "Не удалось скачать обновление.",
            updateRetry = "Повторить",
            myGameHistory = "Игровая активность",
            allMyGames = "Вся активность",
            gameHistory = "Игровая активность",
            historyEmpty = "Активность пока пуста.",
            historyFailed = "Не удалось загрузить активность.",
            loadingHistory = "Загружаем активность…",
            gamesTotal = "Всего игр",
            timePlayed = "Сыграно",
            playHours = ::playHoursRu,
            music = "Музыка",
            musicOn = "Включена",
            musicOff = "Выключена",
        )
}

private fun copyEn(code: String): Copy {
    return Copy(
        online = "online",
        empty = "Empty",
        offline = "Offline",
        noStatus = "No status",
        serversTitle = "Servers",
        offlineShort = "Offline",
        searchingServers = "Looking for servers",
        gamesWithPlayers = { n, word -> "$n $word with players" },
        playersWord = { n -> if (n == 1) "player" else "players" },
        gamesWord = { n -> if (n == 1) "game" else "games" },
        lobbies = { n -> "Lobbies ($n)" },
        players = { n -> "Players ($n)" },
        lobbyTitle = { n -> "Lobby $n" },
        lobbyLabel = { n -> "Lobby $n" },
        lobbyState = ::lobbyStateEn,
        markYou = "You",
        markFriend = "Friend",
        playersOnlineNote = { n -> "$n ${if (n == 1) "player" else "players"} online." },
        listUnavailable = "Player list and lobbies are temporarily unavailable.",
        loadLobbiesFailed = "Couldn't load lobbies.",
        nobodyHere = "Nobody here right now.",
        roomsUnavailable = "Players are online. Rooms are temporarily unavailable.",
        onlineNotInRoom = "These players are online, but not in a room yet.",
        loadListFailed = "Couldn't load the list.",
        signIn = "Sign in",
        signOut = "Sign out",
        waitingBrowser = "Waiting for browser…",
        signInFailed = "Couldn't sign in",
        signInOpenFailed = "Couldn't open sign-in",
        signInTimedOut = "Sign-in timed out",
        profilePartial = "Signed in, but the profile didn't load.",
        signInToSee = "Sign in to see lobbies and players.",
        aboutGame = "About game",
        aboutApp = "About",
        application = "Application",
        version = "Version",
        author = "Author",
        language = "Language",
        choose = "Choose…",
        developer = "Developer",
        publisher = "Publisher",
        genre = "Genre",
        released = "Release date",
        system = "System language",
        gamesTab = "Games",
        accountTab = "Account",
        noDescription = "Description unavailable.",
        loadingGameInfo = "Loading description…",
        gameInfoFailed = "Couldn't load description.",
        account = "Account",
        close = "Close",
        updateTitle = "Update available",
        updateBody = { "NexStatus $it" },
        updateNow = "Update",
        updateLater = "Later",
        updateDownloading = "Downloading…",
        updateFailed = "Couldn't download the update.",
        updateRetry = "Retry",
        myGameHistory = "Play activity",
        allMyGames = "All activity",
        gameHistory = "Play activity",
        historyEmpty = "No play activity yet.",
        historyFailed = "Couldn't load play activity.",
        loadingHistory = "Loading play activity…",
        gamesTotal = "Games",
        timePlayed = "Played",
        playHours = ::playHoursEn,
        music = "Music",
        musicOn = "On",
        musicOff = "Off",
    )
}

private fun oneMany(n: Int, one: String, many: String) = if (n == 1) one else many

private fun copyFr() = copyEn("fr").copy(
    choose = "Choisir…",
    developer = "Développeur", publisher = "Éditeur", genre = "Genre", released = "Date de sortie",
    online = "en ligne", empty = "Vide", offline = "Hors ligne", noStatus = "Pas de statut",
    serversTitle = "Serveurs", offlineShort = "Hors ligne", searchingServers = "Recherche des serveurs",
    gamesWithPlayers = { n, word -> "$n $word avec des joueurs" },
    playersWord = { n -> oneMany(n, "joueur", "joueurs") }, gamesWord = { n -> oneMany(n, "jeu", "jeux") },
    lobbies = { n -> "Salles ($n)" }, players = { n -> "Joueurs ($n)" }, lobbyTitle = { n -> "Salle $n" }, lobbyLabel = { n -> "Salle $n" },
    lobbyState = { s -> when (s) { "searching" -> "Recherche"; "matched" -> "En match"; "full" -> "Complet"; "open" -> "Ouvert"; else -> s } },
    markYou = "Toi", markFriend = "Ami", playersOnlineNote = { n -> "$n ${oneMany(n, "joueur", "joueurs")} en ligne." },
    listUnavailable = "La liste des joueurs et des salles est indisponible pour le moment.",
    loadLobbiesFailed = "Impossible de charger les salles.", nobodyHere = "Personne en ligne pour le moment.",
    roomsUnavailable = "Les joueurs sont là. Les salles sont indisponibles pour le moment.",
    onlineNotInRoom = "Ces joueurs sont en ligne, mais pas encore dans une salle.",
    loadListFailed = "Impossible de charger la liste.", signIn = "Connexion", signOut = "Déconnexion",
    waitingBrowser = "On attend le navigateur…", signInFailed = "Connexion impossible",
    signInOpenFailed = "Impossible d'ouvrir la connexion", signInTimedOut = "La connexion a expiré",
    profilePartial = "Connecté, mais le profil n'a pas chargé.", signInToSee = "Connecte-toi pour voir les salles et les joueurs.",
    aboutGame = "À propos du jeu", aboutApp = "À propos", application = "Application", version = "Version", author = "Auteur",
    language = "Langue", system = "Langue du système", gamesTab = "Jeux", accountTab = "Compte",
    noDescription = "Pas de description.", loadingGameInfo = "Chargement de la description…", gameInfoFailed = "Description introuvable.",
    account = "Compte", close = "Fermer", updateTitle = "Mise à jour disponible", updateNow = "Mettre à jour", updateLater = "Plus tard",
    updateDownloading = "Téléchargement…", updateFailed = "Le téléchargement a échoué.", updateRetry = "Réessayer",
    myGameHistory = "Activité", allMyGames = "Toute l'activité", gameHistory = "Activité",
    historyEmpty = "Pas encore d'activité.", historyFailed = "Impossible de charger l'activité.", loadingHistory = "Chargement de l'activité…",
    gamesTotal = "Jeux", timePlayed = "Joué", playHours = { hoursLabel(it, "h", "min") },
    music = "Musique", musicOn = "Oui", musicOff = "Non",
)

private fun copyFrCa() = copyFr().copy(
    signInToSee = "Connecte-toi pour voir les salles et les joueurs.",
    lobbyState = { s -> when (s) { "searching" -> "Recherche"; "matched" -> "En partie"; "full" -> "Complet"; "open" -> "Ouvert"; else -> s } },
    listUnavailable = "La liste des joueurs et des salles est pas disponible pour le moment.",
    roomsUnavailable = "Les joueurs sont là. Les salles sont pas disponibles pour le moment.",
    waitingBrowser = "On attend le navigateur…",
)

private fun copyDe() = copyEn("de").copy(
    choose = "Auswählen…",
    developer = "Entwickler", publisher = "Herausgeber", genre = "Genre", released = "Erscheinungsdatum",
    online = "online", empty = "Leer", offline = "Offline", noStatus = "Kein Status",
    serversTitle = "Server", offlineShort = "Offline", searchingServers = "Server werden gesucht",
    gamesWithPlayers = { n, word -> "$n $word mit Spielern" },
    playersWord = { n -> if (n == 1) "Spieler" else "Spieler" }, gamesWord = { n -> if (n == 1) "Spiel" else "Spiele" },
    lobbies = { n -> "Räume ($n)" }, players = { n -> "Spieler ($n)" }, lobbyTitle = { n -> "Raum $n" }, lobbyLabel = { n -> "Raum $n" },
    lobbyState = { s -> when (s) { "searching" -> "Suche"; "matched" -> "Im Match"; "full" -> "Voll"; "open" -> "Offen"; else -> s } },
    markYou = "Du", markFriend = "Freund", playersOnlineNote = { n -> "$n Spieler online." },
    listUnavailable = "Spieler- und Raumliste sind gerade nicht da.", loadLobbiesFailed = "Räume konnten nicht geladen werden.",
    nobodyHere = "Gerade ist niemand online.", roomsUnavailable = "Spieler sind da. Raumdetails sind gerade nicht da.",
    onlineNotInRoom = "Diese Spieler sind online, aber noch in keinem Raum.", loadListFailed = "Liste konnte nicht geladen werden.",
    signIn = "Anmelden", signOut = "Abmelden", waitingBrowser = "Warten auf den Browser…",
    signInFailed = "Anmeldung fehlgeschlagen", signInOpenFailed = "Anmeldung ließ sich nicht öffnen", signInTimedOut = "Anmeldung abgelaufen",
    profilePartial = "Angemeldet, aber das Profil kam nicht an.", signInToSee = "Melde dich an, um Räume und Spieler zu sehen.",
    aboutGame = "Zum Spiel", aboutApp = "Über", application = "App", version = "Version", author = "Autor",
    language = "Sprache", system = "Systemsprache", gamesTab = "Spiele", accountTab = "Konto",
    noDescription = "Keine Beschreibung.", loadingGameInfo = "Beschreibung wird geladen…", gameInfoFailed = "Beschreibung nicht geladen.",
    account = "Konto", close = "Schließen", updateTitle = "Update verfügbar", updateNow = "Aktualisieren", updateLater = "Später",
    updateDownloading = "Wird geladen…", updateFailed = "Update konnte nicht geladen werden.", updateRetry = "Nochmal",
    myGameHistory = "Spielaktivität", allMyGames = "Alle Aktivität", gameHistory = "Spielaktivität",
    historyEmpty = "Noch keine Aktivität.", historyFailed = "Aktivität nicht geladen.", loadingHistory = "Aktivität wird geladen…",
    gamesTotal = "Spiele", timePlayed = "Gespielt", playHours = { hoursLabel(it, "Std.", "Min.") },
    music = "Musik", musicOn = "An", musicOff = "Aus",
)

private fun copyIt() = copyEn("it").copy(
    choose = "Scegli…",
    developer = "Sviluppatore", publisher = "Editore", genre = "Genere", released = "Data di uscita",
    online = "online", empty = "Vuoto", offline = "Offline", noStatus = "Nessuno stato",
    serversTitle = "Server", offlineShort = "Offline", searchingServers = "Cerchiamo i server",
    gamesWithPlayers = { n, word -> "$n $word con giocatori" },
    playersWord = { n -> oneMany(n, "giocatore", "giocatori") }, gamesWord = { n -> oneMany(n, "gioco", "giochi") },
    lobbies = { n -> "Stanze ($n)" }, players = { n -> "Giocatori ($n)" }, lobbyTitle = { n -> "Stanza $n" }, lobbyLabel = { n -> "Stanza $n" },
    lobbyState = { s -> when (s) { "searching" -> "Ricerca"; "matched" -> "In partita"; "full" -> "Piena"; "open" -> "Aperta"; else -> s } },
    markYou = "Tu", markFriend = "Amico", playersOnlineNote = { n -> "$n ${oneMany(n, "giocatore", "giocatori")} online." },
    listUnavailable = "Lista giocatori e stanze non disponibile al momento.", loadLobbiesFailed = "Impossibile caricare le stanze.",
    nobodyHere = "Nessuno online in questo momento.", roomsUnavailable = "I giocatori ci sono. Le stanze non sono disponibili.",
    onlineNotInRoom = "Questi giocatori sono online, ma non ancora in una stanza.", loadListFailed = "Impossibile caricare la lista.",
    signIn = "Accedi", signOut = "Esci", waitingBrowser = "Aspettiamo il browser…",
    signInFailed = "Accesso non riuscito", signInOpenFailed = "Impossibile aprire l'accesso", signInTimedOut = "Tempo scaduto",
    profilePartial = "Accesso fatto, ma il profilo non è arrivato.", signInToSee = "Accedi per vedere stanze e giocatori.",
    aboutGame = "Sul gioco", aboutApp = "Info", application = "App", version = "Versione", author = "Autore",
    language = "Lingua", system = "Lingua di sistema", gamesTab = "Giochi", accountTab = "Account",
    noDescription = "Nessuna descrizione.", loadingGameInfo = "Caricamento descrizione…", gameInfoFailed = "Descrizione non caricata.",
    account = "Account", close = "Chiudi", updateTitle = "Aggiornamento disponibile", updateNow = "Aggiorna", updateLater = "Più tardi",
    updateDownloading = "Download…", updateFailed = "Download non riuscito.", updateRetry = "Riprova",
    myGameHistory = "Attività", allMyGames = "Tutta l'attività", gameHistory = "Attività",
    historyEmpty = "Ancora nessuna attività.", historyFailed = "Impossibile caricare l'attività.", loadingHistory = "Caricamento attività…",
    gamesTotal = "Giochi", timePlayed = "Giocato", playHours = { hoursLabel(it, "h", "min") },
    music = "Musica", musicOn = "Sì", musicOff = "No",
)

private fun copyEs() = copyEn("es").copy(
    choose = "Elegir…",
    developer = "Desarrollador", publisher = "Editor", genre = "Género", released = "Fecha de lanzamiento",
    online = "en línea", empty = "Vacío", offline = "Desconectado", noStatus = "Sin estado",
    serversTitle = "Servidores", offlineShort = "Desconectado", searchingServers = "Buscando servidores",
    gamesWithPlayers = { n, word -> "$n $word con jugadores" },
    playersWord = { n -> oneMany(n, "jugador", "jugadores") }, gamesWord = { n -> oneMany(n, "juego", "juegos") },
    lobbies = { n -> "Salas ($n)" }, players = { n -> "Jugadores ($n)" }, lobbyTitle = { n -> "Sala $n" }, lobbyLabel = { n -> "Sala $n" },
    lobbyState = { s -> when (s) { "searching" -> "Buscando"; "matched" -> "En partida"; "full" -> "Llena"; "open" -> "Abierta"; else -> s } },
    markYou = "Tú", markFriend = "Amigo", playersOnlineNote = { n -> "$n ${oneMany(n, "jugador", "jugadores")} en línea." },
    listUnavailable = "La lista de jugadores y salas no está disponible ahora.", loadLobbiesFailed = "No se pudieron cargar las salas.",
    nobodyHere = "Nadie en línea ahora mismo.", roomsUnavailable = "Hay jugadores. Las salas no están disponibles.",
    onlineNotInRoom = "Estos jugadores están en línea, pero aún no en una sala.", loadListFailed = "No se pudo cargar la lista.",
    signIn = "Entrar", signOut = "Salir", waitingBrowser = "Esperando el navegador…",
    signInFailed = "No se pudo entrar", signInOpenFailed = "No se pudo abrir el acceso", signInTimedOut = "Se acabó el tiempo",
    profilePartial = "Entraste, pero el perfil no cargó.", signInToSee = "Entra para ver salas y jugadores.",
    aboutGame = "Sobre el juego", aboutApp = "Info", application = "Aplicación", version = "Versión", author = "Autor",
    language = "Idioma", system = "Idioma del sistema", gamesTab = "Juegos", accountTab = "Cuenta",
    noDescription = "Sin descripción.", loadingGameInfo = "Cargando la descripción…", gameInfoFailed = "No se pudo cargar la descripción.",
    account = "Cuenta", close = "Cerrar", updateTitle = "Actualización disponible", updateNow = "Actualizar", updateLater = "Luego",
    updateDownloading = "Descargando…", updateFailed = "No se pudo descargar la actualización.", updateRetry = "Reintentar",
    myGameHistory = "Actividad", allMyGames = "Toda la actividad", gameHistory = "Actividad",
    historyEmpty = "Todavía no hay actividad.", historyFailed = "No se pudo cargar la actividad.", loadingHistory = "Cargando la actividad…",
    gamesTotal = "Juegos", timePlayed = "Jugado", playHours = { hoursLabel(it, "h", "min") },
    music = "Música", musicOn = "Sí", musicOff = "No",
)

private fun copyEs419() = copyEs().copy(
    nobodyHere = "Nadie en línea ahora.",
    onlineNotInRoom = "Estos jugadores están en línea, pero todavía no en una sala.",
    signInOpenFailed = "No se pudo abrir el acceso",
)

private fun copyNl() = copyEn("nl").copy(
    choose = "Kiezen…",
    developer = "Ontwikkelaar", publisher = "Uitgever", genre = "Genre", released = "Releasedatum",
    online = "online", empty = "Leeg", offline = "Offline", noStatus = "Geen status",
    serversTitle = "Servers", offlineShort = "Offline", searchingServers = "Servers zoeken",
    gamesWithPlayers = { n, word -> "$n $word met spelers" },
    playersWord = { n -> oneMany(n, "speler", "spelers") }, gamesWord = { n -> oneMany(n, "spel", "spellen") },
    lobbies = { n -> "Kamers ($n)" }, players = { n -> "Spelers ($n)" }, lobbyTitle = { n -> "Kamer $n" }, lobbyLabel = { n -> "Kamer $n" },
    lobbyState = { s -> when (s) { "searching" -> "Zoeken"; "matched" -> "In een wedstrijd"; "full" -> "Vol"; "open" -> "Open"; else -> s } },
    markYou = "Jij", markFriend = "Vriend", playersOnlineNote = { n -> "$n ${oneMany(n, "speler", "spelers")} online." },
    listUnavailable = "Spelers- en kamerlijst zijn nu niet beschikbaar.", loadLobbiesFailed = "Kamers laden lukt niet.",
    nobodyHere = "Er is nu niemand online.", roomsUnavailable = "Spelers zijn er. Kamerinfo is nu niet beschikbaar.",
    onlineNotInRoom = "Deze spelers zijn online, maar nog niet in een kamer.", loadListFailed = "Lijst laden lukt niet.",
    signIn = "Inloggen", signOut = "Uitloggen", waitingBrowser = "Wachten op de browser…",
    signInFailed = "Inloggen lukt niet", signInOpenFailed = "Inloggen openen lukt niet", signInTimedOut = "Tijd voorbij",
    profilePartial = "Ingelogd, maar het profiel kwam niet binnen.", signInToSee = "Log in om kamers en spelers te zien.",
    aboutGame = "Over het spel", aboutApp = "Over", application = "App", version = "Versie", author = "Auteur",
    language = "Taal", system = "Systeemtaal", gamesTab = "Spellen", accountTab = "Account",
    noDescription = "Geen beschrijving.", loadingGameInfo = "Beschrijving laden…", gameInfoFailed = "Beschrijving niet geladen.",
    account = "Account", close = "Sluiten", updateTitle = "Update beschikbaar", updateNow = "Updaten", updateLater = "Later",
    updateDownloading = "Downloaden…", updateFailed = "Update downloaden lukt niet.", updateRetry = "Opnieuw",
    myGameHistory = "Activiteit", allMyGames = "Alle activiteit", gameHistory = "Activiteit",
    historyEmpty = "Nog geen activiteit.", historyFailed = "Activiteit laden lukt niet.", loadingHistory = "Activiteit laden…",
    gamesTotal = "Spellen", timePlayed = "Gespeeld", playHours = { hoursLabel(it, "u", "min") },
    music = "Muziek", musicOn = "Aan", musicOff = "Uit",
)

private fun copyPt() = copyEn("pt").copy(
    choose = "Escolher…",
    developer = "Programador", publisher = "Editora", genre = "Género", released = "Data de lançamento",
    online = "online", empty = "Vazio", offline = "Offline", noStatus = "Sem estado",
    serversTitle = "Servidores", offlineShort = "Offline", searchingServers = "À procura de servidores",
    gamesWithPlayers = { n, word -> "$n $word com jogadores" },
    playersWord = { n -> oneMany(n, "jogador", "jogadores") }, gamesWord = { n -> oneMany(n, "jogo", "jogos") },
    lobbies = { n -> "Salas ($n)" }, players = { n -> "Jogadores ($n)" }, lobbyTitle = { n -> "Sala $n" }, lobbyLabel = { n -> "Sala $n" },
    lobbyState = { s -> when (s) { "searching" -> "A procurar"; "matched" -> "Em jogo"; "full" -> "Cheia"; "open" -> "Aberta"; else -> s } },
    markYou = "Tu", markFriend = "Amigo", playersOnlineNote = { n -> "$n ${oneMany(n, "jogador", "jogadores")} online." },
    listUnavailable = "A lista de jogadores e salas está indisponível.", loadLobbiesFailed = "Não foi possível carregar as salas.",
    nobodyHere = "Ninguém online neste momento.", roomsUnavailable = "Há jogadores. As salas estão indisponíveis.",
    onlineNotInRoom = "Estes jogadores estão online, mas ainda não numa sala.", loadListFailed = "Não foi possível carregar a lista.",
    signIn = "Entrar", signOut = "Sair", waitingBrowser = "À espera do navegador…",
    signInFailed = "Não foi possível entrar", signInOpenFailed = "Não foi possível abrir a entrada", signInTimedOut = "O tempo acabou",
    profilePartial = "Entraste, mas o perfil não carregou.", signInToSee = "Entra para ver salas e jogadores.",
    aboutGame = "Sobre o jogo", aboutApp = "Sobre", application = "Aplicação", version = "Versão", author = "Autor",
    language = "Idioma", system = "Idioma do sistema", gamesTab = "Jogos", accountTab = "Conta",
    noDescription = "Sem descrição.", loadingGameInfo = "A carregar a descrição…", gameInfoFailed = "Não foi possível carregar a descrição.",
    account = "Conta", close = "Fechar", updateTitle = "Atualização disponível", updateNow = "Atualizar", updateLater = "Depois",
    updateDownloading = "A transferir…", updateFailed = "Não foi possível transferir a atualização.", updateRetry = "Tentar de novo",
    myGameHistory = "Atividade", allMyGames = "Toda a atividade", gameHistory = "Atividade",
    historyEmpty = "Ainda sem atividade.", historyFailed = "Não foi possível carregar a atividade.", loadingHistory = "A carregar a atividade…",
    gamesTotal = "Jogos", timePlayed = "Jogado", playHours = { hoursLabel(it, "h", "min") },
    music = "Música", musicOn = "Ligada", musicOff = "Desligada",
)

private fun copyPtBr() = copyEn("pt-BR").copy(
    choose = "Escolher…",
    developer = "Desenvolvedor", publisher = "Publicadora", genre = "Gênero", released = "Data de lançamento",
    online = "online", empty = "Vazio", offline = "Offline", noStatus = "Sem status",
    serversTitle = "Servidores", offlineShort = "Offline", searchingServers = "Procurando servidores",
    gamesWithPlayers = { n, word -> "$n $word com jogadores" },
    playersWord = { n -> oneMany(n, "jogador", "jogadores") }, gamesWord = { n -> oneMany(n, "jogo", "jogos") },
    lobbies = { n -> "Salas ($n)" }, players = { n -> "Jogadores ($n)" }, lobbyTitle = { n -> "Sala $n" }, lobbyLabel = { n -> "Sala $n" },
    lobbyState = { s -> when (s) { "searching" -> "Procurando"; "matched" -> "Em partida"; "full" -> "Cheia"; "open" -> "Aberta"; else -> s } },
    markYou = "Você", markFriend = "Amigo", playersOnlineNote = { n -> "$n ${oneMany(n, "jogador", "jogadores")} online." },
    listUnavailable = "A lista de jogadores e salas está indisponível agora.", loadLobbiesFailed = "Não deu para carregar as salas.",
    nobodyHere = "Ninguém online agora.", roomsUnavailable = "Tem jogadores. As salas estão indisponíveis.",
    onlineNotInRoom = "Esses jogadores estão online, mas ainda não em uma sala.", loadListFailed = "Não deu para carregar a lista.",
    signIn = "Entrar", signOut = "Sair", waitingBrowser = "Esperando o navegador…",
    signInFailed = "Não deu para entrar", signInOpenFailed = "Não deu para abrir a entrada", signInTimedOut = "O tempo acabou",
    profilePartial = "Entrou, mas o perfil não carregou.", signInToSee = "Entre para ver salas e jogadores.",
    aboutGame = "Sobre o jogo", aboutApp = "Sobre", application = "Aplicativo", version = "Versão", author = "Autor",
    language = "Idioma", system = "Idioma do sistema", gamesTab = "Jogos", accountTab = "Conta",
    noDescription = "Sem descrição.", loadingGameInfo = "Carregando a descrição…", gameInfoFailed = "Não deu para carregar a descrição.",
    account = "Conta", close = "Fechar", updateTitle = "Atualização disponível", updateNow = "Atualizar", updateLater = "Depois",
    updateDownloading = "Baixando…", updateFailed = "Não deu para baixar a atualização.", updateRetry = "Tentar de novo",
    myGameHistory = "Atividade", allMyGames = "Toda a atividade", gameHistory = "Atividade",
    historyEmpty = "Ainda sem atividade.", historyFailed = "Não deu para carregar a atividade.", loadingHistory = "Carregando a atividade…",
    gamesTotal = "Jogos", timePlayed = "Jogado", playHours = { hoursLabel(it, "h", "min") },
    music = "Música", musicOn = "Ligada", musicOff = "Desligada",
)

private fun copyJa() = copyEn("ja").copy(
    choose = "選択…",
    developer = "開発元", publisher = "発売元", genre = "ジャンル", released = "発売日",
    online = "オンライン", empty = "空", offline = "オフライン", noStatus = "状態なし",
    serversTitle = "サーバー", offlineShort = "オフライン", searchingServers = "サーバーを探しています",
    gamesWithPlayers = { n, word -> "プレイヤーがいる$word $n" },
    playersWord = { _ -> "人" }, gamesWord = { _ -> "本" },
    lobbies = { n -> "ロビー ($n)" }, players = { n -> "プレイヤー ($n)" }, lobbyTitle = { n -> "ロビー $n" }, lobbyLabel = { n -> "ロビー $n" },
    lobbyState = { s -> when (s) { "searching" -> "検索中"; "matched" -> "対戦中"; "full" -> "満員"; "open" -> "公開"; else -> s } },
    markYou = "自分", markFriend = "フレンド", playersOnlineNote = { n -> "$n 人がオンライン。" },
    listUnavailable = "プレイヤーとロビーの一覧は今とれない。", loadLobbiesFailed = "ロビーを読み込めなかった。",
    nobodyHere = "今オンラインの人はいない。", roomsUnavailable = "プレイヤーはいる。部屋の詳細は今とれない。",
    onlineNotInRoom = "この人たちはオンラインだけど、まだ部屋にいない。", loadListFailed = "リストを読み込めなかった。",
    signIn = "サインイン", signOut = "ログアウト", waitingBrowser = "ブラウザを待っています…",
    signInFailed = "サインインできなかった", signInOpenFailed = "サインインを開けなかった", signInTimedOut = "時間切れ",
    profilePartial = "サインインしたけど、プロフィールが来なかった。", signInToSee = "ロビーとプレイヤーを見るにはサインインして。",
    aboutGame = "ゲームについて", aboutApp = "情報", application = "アプリ", version = "バージョン", author = "作者",
    language = "言語", system = "システムの言語", gamesTab = "ゲーム", accountTab = "アカウント",
    noDescription = "説明がない。", loadingGameInfo = "説明を読み込み中…", gameInfoFailed = "説明を読み込めなかった。",
    account = "アカウント", close = "閉じる", updateTitle = "アップデートあり", updateNow = "更新", updateLater = "あとで",
    updateDownloading = "ダウンロード中…", updateFailed = "アップデートを落とせなかった。", updateRetry = "もう一度",
    myGameHistory = "プレイ履歴", allMyGames = "すべての履歴", gameHistory = "プレイ履歴",
    historyEmpty = "まだ履歴がない。", historyFailed = "履歴を読み込めなかった。", loadingHistory = "履歴を読み込み中…",
    gamesTotal = "ゲーム", timePlayed = "プレイ", playHours = { hoursLabel(it, "時間", "分") },
    music = "音楽", musicOn = "オン", musicOff = "オフ",
)

private fun copyKo() = copyEn("ko").copy(
    choose = "선택…",
    developer = "개발사", publisher = "배급사", genre = "장르", released = "출시일",
    online = "온라인", empty = "비어 있음", offline = "오프라인", noStatus = "상태 없음",
    serversTitle = "서버", offlineShort = "오프라인", searchingServers = "서버 찾는 중",
    gamesWithPlayers = { n, word -> "플레이어가 있는 $word $n" },
    playersWord = { _ -> "명" }, gamesWord = { _ -> "개" },
    lobbies = { n -> "로비 ($n)" }, players = { n -> "플레이어 ($n)" }, lobbyTitle = { n -> "로비 $n" }, lobbyLabel = { n -> "로비 $n" },
    lobbyState = { s -> when (s) { "searching" -> "검색 중"; "matched" -> "매치 중"; "full" -> "가득 참"; "open" -> "열림"; else -> s } },
    markYou = "나", markFriend = "친구", playersOnlineNote = { n -> "$n 명 온라인." },
    listUnavailable = "플레이어와 로비 목록을 지금 볼 수 없어요.", loadLobbiesFailed = "로비를 못 불러왔어요.",
    nobodyHere = "지금 온라인인 사람이 없어요.", roomsUnavailable = "플레이어는 있어요. 방 정보는 지금 없어요.",
    onlineNotInRoom = "이 사람들은 온라인이지만 아직 방에 없어요.", loadListFailed = "목록을 못 불러왔어요.",
    signIn = "로그인", signOut = "로그아웃", waitingBrowser = "브라우저를 기다리는 중…",
    signInFailed = "로그인하지 못했어요", signInOpenFailed = "로그인을 열지 못했어요", signInTimedOut = "시간이 끝났어요",
    profilePartial = "로그인은 됐는데 프로필이 안 왔어요.", signInToSee = "로비와 플레이어를 보려면 로그인해요.",
    aboutGame = "게임 정보", aboutApp = "정보", application = "앱", version = "버전", author = "만든 사람",
    language = "언어", system = "시스템 언어", gamesTab = "게임", accountTab = "계정",
    noDescription = "설명이 없어요.", loadingGameInfo = "설명 불러오는 중…", gameInfoFailed = "설명을 못 불러왔어요.",
    account = "계정", close = "닫기", updateTitle = "업데이트 있음", updateNow = "업데이트", updateLater = "나중에",
    updateDownloading = "받는 중…", updateFailed = "업데이트를 받지 못했어요.", updateRetry = "다시",
    myGameHistory = "플레이 기록", allMyGames = "전체 기록", gameHistory = "플레이 기록",
    historyEmpty = "아직 기록이 없어요.", historyFailed = "기록을 못 불러왔어요.", loadingHistory = "기록 불러오는 중…",
    gamesTotal = "게임", timePlayed = "플레이", playHours = { hoursLabel(it, "시간", "분") },
    music = "음악", musicOn = "켜짐", musicOff = "꺼짐",
)

private fun copyZhCn() = copyEn("zh-CN").copy(
    choose = "选择…",
    developer = "开发商", publisher = "发行商", genre = "类型", released = "发售日",
    online = "在线", empty = "空", offline = "离线", noStatus = "无状态",
    serversTitle = "服务器", offlineShort = "离线", searchingServers = "正在找服务器",
    gamesWithPlayers = { n, word -> "$n 个有人的$word" },
    playersWord = { _ -> "人" }, gamesWord = { _ -> "游戏" },
    lobbies = { n -> "房间 ($n)" }, players = { n -> "玩家 ($n)" }, lobbyTitle = { n -> "房间 $n" }, lobbyLabel = { n -> "房间 $n" },
    lobbyState = { s -> when (s) { "searching" -> "搜索中"; "matched" -> "对局中"; "full" -> "已满"; "open" -> "开放"; else -> s } },
    markYou = "你", markFriend = "好友", playersOnlineNote = { n -> "$n 人在线。" },
    listUnavailable = "玩家和房间列表现在看不到。", loadLobbiesFailed = "房间没加载出来。",
    nobodyHere = "现在没有人在线。", roomsUnavailable = "有玩家在。房间详情现在看不到。",
    onlineNotInRoom = "这些玩家在线，但还没进房间。", loadListFailed = "列表没加载出来。",
    signIn = "登录", signOut = "退出登录", waitingBrowser = "正在等浏览器…",
    signInFailed = "没能登录", signInOpenFailed = "没能打开登录", signInTimedOut = "登录超时了",
    profilePartial = "登录了，但资料没过来。", signInToSee = "登录后才能看房间和玩家。",
    aboutGame = "关于游戏", aboutApp = "关于", application = "应用", version = "版本", author = "作者",
    language = "语言", system = "系统语言", gamesTab = "游戏", accountTab = "账户",
    noDescription = "没有简介。", loadingGameInfo = "正在加载简介…", gameInfoFailed = "简介没加载出来。",
    account = "账户", close = "关闭", updateTitle = "有更新", updateNow = "更新", updateLater = "以后",
    updateDownloading = "正在下载…", updateFailed = "更新没下载下来。", updateRetry = "重试",
    myGameHistory = "游玩记录", allMyGames = "全部记录", gameHistory = "游玩记录",
    historyEmpty = "还没有记录。", historyFailed = "记录没加载出来。", loadingHistory = "正在加载记录…",
    gamesTotal = "游戏", timePlayed = "已玩", playHours = { hoursLabel(it, "小时", "分钟") },
    music = "音乐", musicOn = "开", musicOff = "关",
)

private fun copyZhTw() = copyEn("zh-TW").copy(
    choose = "選擇…",
    developer = "開發商", publisher = "發行商", genre = "類型", released = "發售日",
    online = "上線", empty = "空", offline = "離線", noStatus = "無狀態",
    serversTitle = "伺服器", offlineShort = "離線", searchingServers = "正在找伺服器",
    gamesWithPlayers = { n, word -> "$n 個有人的$word" },
    playersWord = { _ -> "人" }, gamesWord = { _ -> "遊戲" },
    lobbies = { n -> "房間 ($n)" }, players = { n -> "玩家 ($n)" }, lobbyTitle = { n -> "房間 $n" }, lobbyLabel = { n -> "房間 $n" },
    lobbyState = { s -> when (s) { "searching" -> "搜尋中"; "matched" -> "對局中"; "full" -> "已滿"; "open" -> "開放"; else -> s } },
    markYou = "你", markFriend = "好友", playersOnlineNote = { n -> "$n 人上線。" },
    listUnavailable = "玩家和房間清單現在看不到。", loadLobbiesFailed = "房間沒載入。",
    nobodyHere = "現在沒有人在線上。", roomsUnavailable = "有玩家在。房間詳情現在看不到。",
    onlineNotInRoom = "這些玩家在線上，但還沒進房間。", loadListFailed = "清單沒載入。",
    signIn = "登入", signOut = "登出", waitingBrowser = "正在等瀏覽器…",
    signInFailed = "沒能登入", signInOpenFailed = "沒能打開登入", signInTimedOut = "登入逾時了",
    profilePartial = "登入了，但資料沒過來。", signInToSee = "登入後才能看房間和玩家。",
    aboutGame = "關於遊戲", aboutApp = "關於", application = "應用程式", version = "版本", author = "作者",
    language = "語言", system = "系統語言", gamesTab = "遊戲", accountTab = "帳戶",
    noDescription = "沒有簡介。", loadingGameInfo = "正在載入簡介…", gameInfoFailed = "簡介沒載入。",
    account = "帳戶", close = "關閉", updateTitle = "有更新", updateNow = "更新", updateLater = "以後",
    updateDownloading = "正在下載…", updateFailed = "更新沒下載下來。", updateRetry = "重試",
    myGameHistory = "遊玩紀錄", allMyGames = "全部紀錄", gameHistory = "遊玩紀錄",
    historyEmpty = "還沒有紀錄。", historyFailed = "紀錄沒載入。", loadingHistory = "正在載入紀錄…",
    gamesTotal = "遊戲", timePlayed = "已玩", playHours = { hoursLabel(it, "小時", "分鐘") },
    music = "音樂", musicOn = "開", musicOff = "關",
)

private fun hoursLabel(seconds: Long, hour: String, minute: String): String {
    val total = seconds.coerceAtLeast(0)
    val hours = total / 3600
    val minutes = (total % 3600) / 60
    return when {
        hours > 0 -> "$hours $hour"
        minutes > 0 -> "$minutes $minute"
        else -> "0 $minute"
    }
}

private fun playHoursRu(seconds: Long) = hoursLabel(seconds, "ч", "мин")

private fun playHoursEn(seconds: Long) = hoursLabel(seconds, "h", "min")

private fun lobbyStateRu(state: String) = when (state) {
    "searching" -> "Поиск"
    "matched" -> "В матче"
    "full" -> "Полно"
    "open" -> "Открыто"
    else -> state
}

private fun lobbyStateEn(state: String) = when (state) {
    "searching" -> "Searching"
    "matched" -> "In match"
    "full" -> "Full"
    "open" -> "Open"
    else -> state
}

private fun playersWordRu(count: Int) = when {
    count % 10 == 1 && count % 100 != 11 -> "игрок"
    count % 10 in 2..4 && count % 100 !in 12..14 -> "игрока"
    else -> "игроков"
}

private fun gamesWordRu(count: Int) = when {
    count % 10 == 1 && count % 100 != 11 -> "игра"
    count % 10 in 2..4 && count % 100 !in 12..14 -> "игры"
    else -> "игр"
}

fun cleanText(value: String?): String {
    val text = value?.trim().orEmpty()
    return if (text.isEmpty() || text.equals("null", ignoreCase = true) || text.equals("undefined", ignoreCase = true)) "" else text
}
