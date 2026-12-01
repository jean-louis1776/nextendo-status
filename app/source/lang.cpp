#include "lang.hpp"

#include <switch.h>

namespace {

Text pack(
    const char* code, const char* native,
    const char* language, const char* system,
    const char* servers, const char* account, const char* credits,
    const char* music, const char* on, const char* off,
    const char* author, const char* version, const char* thanks,
    const char* signIn, const char* scanQr, const char* signedIn, const char* friendCode,
    const char* online, const char* noStatus, const char* offline, const char* updated,
    const char* loadingServers, const char* noServers, const char* signInToSee,
    const char* loadLobbiesFailed, const char* loading,
    const char* back, const char* menu, const char* select, const char* openBtn, const char* logOut, const char* exit,
    const char* you, const char* pal,
    const char* searching, const char* inMatch, const char* full, const char* openState,
    const char* liveUnavailable, const char* nobodyOnline, const char* roomsUnavailable, const char* notInRoom,
    const char* updateAvailable, const char* pressInstall, const char* downloading, const char* installed, const char* pressClose, const char* updateFailed, const char* pressRetry,
    const char* lobbies, const char* players, const char* lobby,
    const char* playerOne, const char* playerMany, const char* inRoomOne, const char* inRoomMany, const char* onlineTail) {
    return {
        code, native, language, system, servers, account, credits, music, on, off, author, version, thanks,
        signIn, scanQr, signedIn, friendCode, online, noStatus, offline, updated, loadingServers, noServers, signInToSee,
        loadLobbiesFailed, loading, back, menu, select, openBtn, logOut, exit, you, pal, searching, inMatch, full, openState,
        liveUnavailable, nobodyOnline, roomsUnavailable, notInRoom, updateAvailable, pressInstall, downloading, installed, pressClose,
        updateFailed, pressRetry, lobbies, players, lobby, playerOne, playerMany, inRoomOne, inRoomMany, onlineTail,
    };
}

Text english(const char* code, const char* native) {
    return pack(
        code, native,
        "Language", "System language",
        "Servers", "Account", "Credits",
        "Music", "On", "Off",
        "Author", "Version", "Thanks for the API.",
        "Sign in", "Scan the QR code with your phone.", "Signed in", "Friend code",
        "Online", "No status", "Offline", "Updated",
        "Loading servers...", "Couldn't load servers", "Sign in to see lobby and player information.",
        "Couldn't load lobby details.", "Loading...",
        "Back", "Menu", "Select", "Open", "Log out", "Exit",
        "You", "Friend",
        "Searching", "In a match", "Full", "Open",
        "Live player and lobby details are temporarily unavailable.",
        "Nobody is online right now.",
        "Player presence is live. Room details are temporarily unavailable.",
        "These players are online but are not in a room yet.",
        "Update available", "Press A to install.", "Downloading update...", "Installation complete", "Press A to close.", "Update failed", "Press A to try again, B to cancel.",
        "Lobbies", "Players", "Lobby",
        "player", "players", "player in rooms", "players in rooms", "online.");
}

Text textFor(const std::string& code) {
    if (code == "fr") return pack(
        "fr", "Français",
        "Langue", "Langue du système",
        "Serveurs", "Compte", "Crédits",
        "Musique", "Oui", "Non",
        "Auteur", "Version", "Merci pour l'API.",
        "Connexion", "Scanne le QR avec ton téléphone.", "Connecté", "Code ami",
        "En ligne", "Pas de statut", "Hors ligne", "Mis à jour",
        "Chargement des serveurs...", "Serveurs introuvables", "Connecte-toi pour voir les salles et les joueurs.",
        "Impossible de charger les salles.", "Chargement...",
        "Retour", "Menu", "Choisir", "Ouvrir", "Déconnexion", "Quitter",
        "Toi", "Ami",
        "Recherche", "En match", "Complet", "Ouvert",
        "La liste des joueurs et des salles est indisponible pour le moment.",
        "Personne en ligne pour le moment.",
        "Les joueurs sont là. Les salles sont indisponibles pour le moment.",
        "Ces joueurs sont en ligne, mais pas encore dans une salle.",
        "Mise à jour disponible", "Appuie sur A pour installer.", "Téléchargement...", "Installation terminée", "Appuie sur A pour fermer.", "Échec de la mise à jour", "A pour réessayer, B pour annuler.",
        "Salles", "Joueurs", "Salle",
        "joueur", "joueurs", "en salle", "en salle", "en ligne.");
    if (code == "fr-CA") return pack(
        "fr-CA", "Français (Canada)",
        "Langue", "Langue du système",
        "Serveurs", "Compte", "Crédits",
        "Musique", "Oui", "Non",
        "Auteur", "Version", "Merci pour l'API.",
        "Connexion", "Scanne le QR avec ton téléphone.", "Connecté", "Code d'ami",
        "En ligne", "Pas de statut", "Hors ligne", "Mis à jour",
        "Chargement des serveurs...", "Serveurs introuvables", "Connecte-toi pour voir les salles et les joueurs.",
        "Impossible de charger les salles.", "Chargement...",
        "Retour", "Menu", "Choisir", "Ouvrir", "Déconnexion", "Quitter",
        "Toi", "Ami",
        "Recherche", "En partie", "Complet", "Ouvert",
        "La liste des joueurs et des salles est pas disponible pour le moment.",
        "Personne en ligne pour le moment.",
        "Les joueurs sont là. Les salles sont pas disponibles pour le moment.",
        "Ces joueurs sont en ligne, mais pas encore dans une salle.",
        "Mise à jour disponible", "Appuie sur A pour installer.", "Téléchargement...", "Installation terminée", "Appuie sur A pour fermer.", "La mise à jour a échoué", "A pour réessayer, B pour annuler.",
        "Salles", "Joueurs", "Salle",
        "joueur", "joueurs", "en salle", "en salle", "en ligne.");
    if (code == "de") return pack(
        "de", "Deutsch",
        "Sprache", "Systemsprache",
        "Server", "Konto", "Credits",
        "Musik", "An", "Aus",
        "Autor", "Version", "Danke für die API.",
        "Anmelden", "QR-Code mit dem Handy scannen.", "Angemeldet", "Freundescode",
        "Online", "Kein Status", "Offline", "Aktualisiert",
        "Server werden geladen...", "Server nicht geladen", "Melde dich an, um Räume und Spieler zu sehen.",
        "Räume konnten nicht geladen werden.", "Laden...",
        "Zurück", "Menü", "Wählen", "Öffnen", "Abmelden", "Beenden",
        "Du", "Freund",
        "Suche", "Im Match", "Voll", "Offen",
        "Spieler- und Raumliste sind gerade nicht da.",
        "Gerade ist niemand online.",
        "Spieler sind da. Raumdetails sind gerade nicht da.",
        "Diese Spieler sind online, aber noch in keinem Raum.",
        "Update verfügbar", "A drücken zum Installieren.", "Update wird geladen...", "Installation fertig", "A drücken zum Schließen.", "Update fehlgeschlagen", "A erneut, B abbrechen.",
        "Räume", "Spieler", "Raum",
        "Spieler", "Spieler", "in Räumen", "in Räumen", "online.");
    if (code == "it") return pack(
        "it", "Italiano",
        "Lingua", "Lingua di sistema",
        "Server", "Account", "Crediti",
        "Musica", "Sì", "No",
        "Autore", "Versione", "Grazie per l'API.",
        "Accedi", "Inquadra il QR con il telefono.", "Accesso fatto", "Codice amico",
        "Online", "Nessuno stato", "Offline", "Aggiornato",
        "Caricamento server...", "Server non caricati", "Accedi per vedere stanze e giocatori.",
        "Impossibile caricare le stanze.", "Caricamento...",
        "Indietro", "Menu", "Scegli", "Apri", "Esci", "Chiudi",
        "Tu", "Amico",
        "Ricerca", "In partita", "Piena", "Aperta",
        "Lista giocatori e stanze non disponibile al momento.",
        "Nessuno online in questo momento.",
        "I giocatori ci sono. Le stanze non sono disponibili.",
        "Questi giocatori sono online, ma non ancora in una stanza.",
        "Aggiornamento disponibile", "Premi A per installare.", "Download...", "Installazione completata", "Premi A per chiudere.", "Aggiornamento non riuscito", "A per riprovare, B per annullare.",
        "Stanze", "Giocatori", "Stanza",
        "giocatore", "giocatori", "in stanza", "in stanza", "online.");
    if (code == "es") return pack(
        "es", "Español",
        "Idioma", "Idioma del sistema",
        "Servidores", "Cuenta", "Créditos",
        "Música", "Sí", "No",
        "Autor", "Versión", "Gracias por la API.",
        "Entrar", "Escanea el QR con el móvil.", "Sesión iniciada", "Código de amigo",
        "En línea", "Sin estado", "Desconectado", "Actualizado",
        "Cargando servidores...", "No se pudieron cargar los servidores", "Entra para ver salas y jugadores.",
        "No se pudieron cargar las salas.", "Cargando...",
        "Atrás", "Menú", "Elegir", "Abrir", "Salir", "Cerrar",
        "Tú", "Amigo",
        "Buscando", "En partida", "Llena", "Abierta",
        "La lista de jugadores y salas no está disponible ahora.",
        "Nadie en línea ahora mismo.",
        "Hay jugadores. Las salas no están disponibles.",
        "Estos jugadores están en línea, pero aún no en una sala.",
        "Actualización disponible", "Pulsa A para instalar.", "Descargando...", "Instalación lista", "Pulsa A para cerrar.", "La actualización falló", "A para reintentar, B para cancelar.",
        "Salas", "Jugadores", "Sala",
        "jugador", "jugadores", "en sala", "en sala", "en línea.");
    if (code == "es-419") return pack(
        "es-419", "Español (Latinoamérica)",
        "Idioma", "Idioma del sistema",
        "Servidores", "Cuenta", "Créditos",
        "Música", "Sí", "No",
        "Autor", "Versión", "Gracias por la API.",
        "Entrar", "Escanea el QR con el celular.", "Sesión iniciada", "Código de amigo",
        "En línea", "Sin estado", "Desconectado", "Actualizado",
        "Cargando servidores...", "No se pudieron cargar los servidores", "Entra para ver salas y jugadores.",
        "No se pudieron cargar las salas.", "Cargando...",
        "Atrás", "Menú", "Elegir", "Abrir", "Salir", "Cerrar",
        "Tú", "Amigo",
        "Buscando", "En partida", "Llena", "Abierta",
        "La lista de jugadores y salas no está disponible ahora.",
        "Nadie en línea ahora.",
        "Hay jugadores. Las salas no están disponibles.",
        "Estos jugadores están en línea, pero todavía no en una sala.",
        "Actualización disponible", "Oprime A para instalar.", "Descargando...", "Instalación lista", "Oprime A para cerrar.", "La actualización falló", "A para reintentar, B para cancelar.",
        "Salas", "Jugadores", "Sala",
        "jugador", "jugadores", "en sala", "en sala", "en línea.");
    if (code == "nl") return pack(
        "nl", "Nederlands",
        "Taal", "Systeemtaal",
        "Servers", "Account", "Credits",
        "Muziek", "Aan", "Uit",
        "Auteur", "Versie", "Bedankt voor de API.",
        "Inloggen", "Scan de QR met je telefoon.", "Ingelogd", "Vriendcode",
        "Online", "Geen status", "Offline", "Bijgewerkt",
        "Servers laden...", "Servers niet geladen", "Log in om kamers en spelers te zien.",
        "Kamers laden lukt niet.", "Laden...",
        "Terug", "Menu", "Kiezen", "Openen", "Uitloggen", "Afsluiten",
        "Jij", "Vriend",
        "Zoeken", "In een wedstrijd", "Vol", "Open",
        "Spelers- en kamerlijst zijn nu niet beschikbaar.",
        "Er is nu niemand online.",
        "Spelers zijn er. Kamerinfo is nu niet beschikbaar.",
        "Deze spelers zijn online, maar nog niet in een kamer.",
        "Update beschikbaar", "Druk op A om te installeren.", "Downloaden...", "Installatie klaar", "Druk op A om te sluiten.", "Update mislukt", "A opnieuw, B annuleren.",
        "Kamers", "Spelers", "Kamer",
        "speler", "spelers", "in kamers", "in kamers", "online.");
    if (code == "pt") return pack(
        "pt", "Português",
        "Idioma", "Idioma do sistema",
        "Servidores", "Conta", "Créditos",
        "Música", "Ligada", "Desligada",
        "Autor", "Versão", "Obrigado pela API.",
        "Entrar", "Lê o QR com o telemóvel.", "Sessão iniciada", "Código de amigo",
        "Online", "Sem estado", "Offline", "Atualizado",
        "A carregar servidores...", "Não foi possível carregar os servidores", "Entra para ver salas e jogadores.",
        "Não foi possível carregar as salas.", "A carregar...",
        "Voltar", "Menu", "Escolher", "Abrir", "Sair da conta", "Sair",
        "Tu", "Amigo",
        "A procurar", "Em jogo", "Cheia", "Aberta",
        "A lista de jogadores e salas está indisponível.",
        "Ninguém online neste momento.",
        "Há jogadores. As salas estão indisponíveis.",
        "Estes jogadores estão online, mas ainda não numa sala.",
        "Atualização disponível", "Carrega em A para instalar.", "A transferir...", "Instalação concluída", "Carrega em A para fechar.", "A atualização falhou", "A para tentar de novo, B para cancelar.",
        "Salas", "Jogadores", "Sala",
        "jogador", "jogadores", "em sala", "em sala", "online.");
    if (code == "pt-BR") return pack(
        "pt-BR", "Português (Brasil)",
        "Idioma", "Idioma do sistema",
        "Servidores", "Conta", "Créditos",
        "Música", "Ligada", "Desligada",
        "Autor", "Versão", "Valeu pela API.",
        "Entrar", "Escaneia o QR com o celular.", "Sessão iniciada", "Código de amigo",
        "Online", "Sem status", "Offline", "Atualizado",
        "Carregando servidores...", "Não deu para carregar os servidores", "Entre para ver salas e jogadores.",
        "Não deu para carregar as salas.", "Carregando...",
        "Voltar", "Menu", "Escolher", "Abrir", "Sair da conta", "Sair",
        "Você", "Amigo",
        "Procurando", "Em partida", "Cheia", "Aberta",
        "A lista de jogadores e salas está indisponível agora.",
        "Ninguém online agora.",
        "Tem jogadores. As salas estão indisponíveis.",
        "Esses jogadores estão online, mas ainda não em uma sala.",
        "Atualização disponível", "Aperte A para instalar.", "Baixando...", "Instalação concluída", "Aperte A para fechar.", "A atualização falhou", "A para tentar de novo, B para cancelar.",
        "Salas", "Jogadores", "Sala",
        "jogador", "jogadores", "na sala", "na sala", "online.");
    if (code == "ru") return pack(
        "ru", "Русский",
        "Язык", "Системный язык",
        "Серверы", "Аккаунт", "Авторы",
        "Музыка", "Вкл", "Выкл",
        "Автор", "Версия", "Спасибо за API.",
        "Войти", "Сканируй QR телефоном.", "Вход выполнен", "Код друга",
        "Онлайн", "Нет статуса", "Оффлайн", "Обновлено",
        "Загрузка серверов...", "Не удалось загрузить серверы", "Войди, чтобы увидеть лобби и игроков.",
        "Не удалось загрузить лобби.", "Загрузка...",
        "Назад", "Меню", "Выбрать", "Открыть", "Выйти", "Закрыть",
        "Вы", "Друг",
        "Поиск", "В матче", "Полно", "Открыто",
        "Список игроков и лобби сейчас недоступен.",
        "Сейчас никого нет в сети.",
        "Игроки на месте. Комнаты сейчас недоступны.",
        "Эти игроки онлайн, но ещё не в комнате.",
        "Доступно обновление", "Нажми A, чтобы установить.", "Загрузка обновления...", "Установка завершена", "Нажми A, чтобы закрыть.", "Обновление не удалось", "A ещё раз, B отмена.",
        "Лобби", "Игроки", "Лобби",
        "игрок", "игрока", "в комнатах", "в комнатах", "онлайн.");
    if (code == "ja") return pack(
        "ja", "日本語",
        "言語", "システムの言語",
        "サーバー", "アカウント", "クレジット",
        "音楽", "オン", "オフ",
        "作者", "バージョン", "API をありがとう。",
        "サインイン", "スマホで QR を読み取って。", "サインイン済み", "フレンドコード",
        "オンライン", "状態なし", "オフライン", "更新",
        "サーバーを読み込み中...", "サーバーを読み込めなかった", "ロビーとプレイヤーを見るにはサインインして。",
        "ロビーを読み込めなかった。", "読み込み中...",
        "戻る", "メニュー", "選ぶ", "開く", "ログアウト", "終了",
        "自分", "フレンド",
        "検索中", "対戦中", "満員", "公開",
        "プレイヤーとロビーの一覧は今とれない。",
        "今オンラインの人はいない。",
        "プレイヤーはいる。部屋の詳細は今とれない。",
        "この人たちはオンラインだけど、まだ部屋にいない。",
        "アップデートあり", "A でインストール。", "ダウンロード中...", "インストール完了", "A で閉じる。", "アップデート失敗", "A でもう一度、B でキャンセル。",
        "ロビー", "プレイヤー", "ロビー",
        "人", "人", "部屋内", "部屋内", "オンライン。");
    if (code == "ko") return pack(
        "ko", "한국어",
        "언어", "시스템 언어",
        "서버", "계정", "크레딧",
        "음악", "켜짐", "꺼짐",
        "만든 사람", "버전", "API 고마워요.",
        "로그인", "휴대폰으로 QR을 스캔해요.", "로그인됨", "프렌드 코드",
        "온라인", "상태 없음", "오프라인", "업데이트됨",
        "서버 불러오는 중...", "서버를 못 불러왔어요", "로비와 플레이어를 보려면 로그인해요.",
        "로비를 못 불러왔어요.", "불러오는 중...",
        "뒤로", "메뉴", "선택", "열기", "로그아웃", "종료",
        "나", "친구",
        "검색 중", "매치 중", "가득 참", "열림",
        "플레이어와 로비 목록을 지금 볼 수 없어요.",
        "지금 온라인인 사람이 없어요.",
        "플레이어는 있어요. 방 정보는 지금 없어요.",
        "이 사람들은 온라인이지만 아직 방에 없어요.",
        "업데이트 있음", "A로 설치해요.", "받는 중...", "설치 완료", "A로 닫아요.", "업데이트 실패", "A 다시, B 취소.",
        "로비", "플레이어", "로비",
        "명", "명", "방 안", "방 안", "온라인.");
    if (code == "zh-CN") return pack(
        "zh-CN", "简体中文",
        "语言", "系统语言",
        "服务器", "账户", "制作人员",
        "音乐", "开", "关",
        "作者", "版本", "谢谢提供 API。",
        "登录", "用手机扫二维码。", "已登录", "好友代码",
        "在线", "无状态", "离线", "已更新",
        "正在加载服务器...", "服务器没加载出来", "登录后才能看房间和玩家。",
        "房间没加载出来。", "加载中...",
        "返回", "菜单", "选择", "打开", "退出登录", "退出",
        "你", "好友",
        "搜索中", "对局中", "已满", "开放",
        "玩家和房间列表现在看不到。",
        "现在没有人在线。",
        "有玩家在。房间详情现在看不到。",
        "这些玩家在线，但还没进房间。",
        "有更新", "按 A 安装。", "正在下载...", "安装完成", "按 A 关闭。", "更新失败", "A 重试，B 取消。",
        "房间", "玩家", "房间",
        "人", "人", "在房间", "在房间", "在线。");
    if (code == "zh-TW") return pack(
        "zh-TW", "繁體中文",
        "語言", "系統語言",
        "伺服器", "帳戶", "製作人員",
        "音樂", "開", "關",
        "作者", "版本", "謝謝提供 API。",
        "登入", "用手機掃 QR code。", "已登入", "好友代碼",
        "上線", "無狀態", "離線", "已更新",
        "正在載入伺服器...", "伺服器沒載入", "登入後才能看房間和玩家。",
        "房間沒載入。", "載入中...",
        "返回", "選單", "選擇", "打開", "登出", "結束",
        "你", "好友",
        "搜尋中", "對局中", "已滿", "開放",
        "玩家和房間清單現在看不到。",
        "現在沒有人在線上。",
        "有玩家在。房間詳情現在看不到。",
        "這些玩家在線上，但還沒進房間。",
        "有更新", "按 A 安裝。", "正在下載...", "安裝完成", "按 A 關閉。", "更新失敗", "A 重試，B 取消。",
        "房間", "玩家", "房間",
        "人", "人", "在房間", "在房間", "在線。");
    if (code == "en-GB") return english("en-GB", "English (UK)");
    return english("en-US", "English (US)");
}

const char* kOrder[] = {
    "", "de", "en-GB", "en-US", "es", "es-419", "fr", "fr-CA", "it", "nl", "pt", "pt-BR", "ru", "ja", "ko", "zh-CN", "zh-TW",
};
constexpr int kOrderN = sizeof(kOrder) / sizeof(kOrder[0]);

std::string gSaved;
std::string gActive = "en-US";
Text gText = english("en-US", "English (US)");

}  // namespace

const Text& ui() { return gText; }
const std::string& uiCode() { return gActive; }
const std::string& uiSaved() { return gSaved; }

const char* uiChoiceLabel() {
    return gSaved.empty() ? gText.system : gText.native;
}

std::string uiActiveLabel() {
    if (gSaved.empty()) return std::string(gText.system) + "  ·  " + gText.native;
    return gText.native;
}

std::string systemLang() {
    static bool ready = false;
    if (!ready) ready = R_SUCCEEDED(setInitialize());
    if (!ready) return "en-US";
    u64 raw = 0;
    SetLanguage lang = SetLanguage_ENUS;
    if (R_SUCCEEDED(setGetSystemLanguage(&raw)) && R_SUCCEEDED(setMakeLanguage(raw, &lang))) {
        switch (lang) {
        case SetLanguage_JA: return "ja";
        case SetLanguage_ENUS: return "en-US";
        case SetLanguage_FR: return "fr";
        case SetLanguage_DE: return "de";
        case SetLanguage_IT: return "it";
        case SetLanguage_ES: return "es";
        case SetLanguage_ZHCN:
        case SetLanguage_ZHHANS: return "zh-CN";
        case SetLanguage_KO: return "ko";
        case SetLanguage_NL: return "nl";
        case SetLanguage_PT: return "pt";
        case SetLanguage_RU: return "ru";
        case SetLanguage_ZHTW:
        case SetLanguage_ZHHANT: return "zh-TW";
        case SetLanguage_ENGB: return "en-GB";
        case SetLanguage_FRCA: return "fr-CA";
        case SetLanguage_ES419: return "es-419";
        case SetLanguage_PTBR: return "pt-BR";
        default: break;
        }
    }
    return "en-US";
}

void uiUse(const std::string& saved) {
    gSaved = saved;
    gActive = saved.empty() ? systemLang() : saved;
    gText = textFor(gActive);
}

std::string uiCycle(int dir) {
    int index = 0;
    for (int i = 0; i < kOrderN; ++i)
        if (gSaved == kOrder[i]) index = i;
    index = (index + dir + kOrderN) % kOrderN;
    uiUse(kOrder[index]);
    return gSaved;
}

int uiLangCount() { return kOrderN; }

const char* uiLangCode(int index) {
    if (index < 0 || index >= kOrderN) return "";
    return kOrder[index];
}

std::string uiLangName(int index) {
    if (index < 0 || index >= kOrderN) return {};
    if (kOrder[index][0] == '\0') return gText.system;
    return textFor(kOrder[index]).native;
}

std::string uiCount(int n, const char* word) {
    std::string s = std::to_string(n);
    if (word && word[0]) {
        const auto lead = static_cast<unsigned char>(word[0]);
        const bool cjk = lead >= 0xE3 && lead <= 0xED;
        if (!cjk) s += ' ';
        s += word;
    }
    return s;
}

std::string uiBanner(int n) {
    if (gActive == "ru") {
        const int mod10 = n % 10;
        const int mod100 = n % 100;
        const char* word = (mod10 == 1 && mod100 != 11) ? "игрок" : (mod10 >= 2 && mod10 <= 4 && (mod100 < 12 || mod100 > 14)) ? "игрока" : "игроков";
        return uiCount(n, word);
    }
    return uiCount(n, n == 1 ? gText.playerOne : gText.playerMany);
}

std::string uiRoomWord(int n) {
    return n == 1 ? gText.inRoomOne : gText.inRoomMany;
}

std::string uiLobby(int n) {
    return std::string(gText.lobby) + " " + std::to_string(n);
}

std::string uiParen(const char* word, int n) {
    return std::string(word) + " (" + std::to_string(n) + ")";
}

std::string uiPlayersOnline(int n) {
    return uiBanner(n) + " " + gText.onlineTail;
}

const char* uiMark(const std::string& mark) {
    if (mark == "You") return gText.you;
    if (mark == "Friend") return gText.pal;
    return mark.c_str();
}

const char* uiState(const std::string& state) {
    if (state == "searching") return gText.searching;
    if (state == "matched") return gText.inMatch;
    if (state == "full") return gText.full;
    if (state == "open") return gText.openState;
    return nullptr;
}
