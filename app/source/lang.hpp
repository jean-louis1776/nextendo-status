#pragma once

#include <string>

// Homebrew UI copy. The overlay stays English and does not use this.
struct Text {
    const char* code;
    const char* native;
    const char* language;
    const char* system;
    const char* servers;
    const char* account;
    const char* credits;
    const char* music;
    const char* on;
    const char* off;
    const char* author;
    const char* version;
    const char* thanks;
    const char* signIn;
    const char* scanQr;
    const char* signedIn;
    const char* friendCode;
    const char* online;
    const char* noStatus;
    const char* offline;
    const char* updated;
    const char* loadingServers;
    const char* noServers;
    const char* signInToSee;
    const char* loadLobbiesFailed;
    const char* loading;
    const char* back;
    const char* menu;
    const char* select;
    const char* openBtn;
    const char* logOut;
    const char* exit;
    const char* you;
    const char* pal;
    const char* searching;
    const char* inMatch;
    const char* full;
    const char* openState;
    const char* liveUnavailable;
    const char* nobodyOnline;
    const char* roomsUnavailable;
    const char* notInRoom;
    const char* updateAvailable;
    const char* pressInstall;
    const char* downloading;
    const char* installed;
    const char* pressClose;
    const char* updateFailed;
    const char* pressRetry;
    const char* lobbies;
    const char* players;
    const char* lobby;
    const char* playerOne;
    const char* playerMany;
    const char* inRoomOne;
    const char* inRoomMany;
    const char* onlineTail;
};

const Text& ui();
const std::string& uiCode();
const std::string& uiSaved();
const char* uiChoiceLabel();
std::string uiActiveLabel();
std::string systemLang();
void uiUse(const std::string& saved);
std::string uiCycle(int dir);
int uiLangCount();
const char* uiLangCode(int index);
std::string uiLangName(int index);

std::string uiCount(int n, const char* word);
std::string uiBanner(int n);
std::string uiRoomWord(int n);
std::string uiLobby(int n);
std::string uiParen(const char* word, int n);
std::string uiPlayersOnline(int n);
const char* uiMark(const std::string& mark);
const char* uiState(const std::string& state);
