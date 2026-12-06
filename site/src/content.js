export const REPO = "https://github.com/jean-louis1776/nextendo-status"
export const ISSUES = `${REPO}/issues`
export const ZIP = `${REPO}/releases/latest/download/nexstatus.zip`
export const APK = `${REPO}/releases/latest/download/nexstatus.apk`

export const features = [
  {
    mark: "◉",
    title: "Server list",
    text: "Game icons, online or offline, and how many people are playing. Busiest games stay at the top.",
  },
  {
    mark: "▣",
    title: "Lobbies",
    text: "Sign in and open a game. Rooms, modes, places, and who is actually in them.",
  },
  {
    mark: "▢",
    title: "Overlay",
    text: "The same public counts from Ultrahand, without leaving the game you are already in.",
  },
  {
    mark: "▤",
    title: "Android",
    text: "The same list in your pocket, plus an about page with screenshots, developer, and release date.",
  },
]

export const shots = [
  { src: "/shots/android-games.png", label: "Games", wide: false },
  { src: "/shots/android-lobbies.jpg", label: "Lobbies", wide: false },
  { src: "/shots/android-about.jpg", label: "About a game", wide: false },
  { src: "/shots/android-account.png", label: "Account", wide: false },
  { src: "/shots/switch-servers.jpg", label: "Console · servers", wide: true },
  { src: "/shots/switch-lobbies.jpg", label: "Console · lobbies", wide: true },
  { src: "/shots/overlay-menu.jpg", label: "Ultrahand", wide: true },
  { src: "/shots/overlay-servers.jpg", label: "Overlay · servers", wide: true },
  { src: "/shots/overlay-lobbies.jpg", label: "Overlay · a lobby", wide: true },
]

export const pages = {
  terms: {
    title: "Terms of Use",
    updated: "2026-12-05",
    sections: [
      {
        heading: "1. Project status",
        paragraphs: [
          "NexStatus is an unofficial community project and is not affiliated with Nintendo or Nextendo.",
        ],
      },
      {
        heading: "2. Service scope",
        paragraphs: [
          "NexStatus displays public server/player counts and, after sign-in, account-related data provided by Nextendo APIs.",
        ],
      },
      {
        heading: "3. No warranty",
        paragraphs: [
          "The app and this site are provided as is, without warranties of availability, compatibility, or uninterrupted operation.",
        ],
      },
      {
        heading: "4. Acceptable use",
        list: [
          "Use the software only for lawful purposes.",
          "Do not abuse the API, scrape aggressively, or interfere with service operation.",
          "Do not attempt to bypass platform or account restrictions.",
        ],
      },
      {
        heading: "5. Contact",
        paragraphs: [
          { before: "For issues and requests, use ", link: "GitHub Issues", href: ISSUES, after: "." },
        ],
      },
    ],
  },
  privacy: {
    title: "Privacy Policy",
    updated: "2026-12-05",
    sections: [
      {
        heading: "1. Data we process",
        list: [
          "Public Nextendo server data (counts, status, lobby/player lists where available).",
          "Nextendo OAuth tokens needed for sign-in features.",
          "Local settings, such as language and music toggle.",
        ],
      },
      {
        heading: "2. Storage location",
        paragraphs: ["Data is stored locally on your device:"],
        list: [
          "Switch: sdmc:/config/nexstatus/config.ini",
          "Android: app-private storage managed by Android",
        ],
      },
      {
        heading: "3. Sharing",
        paragraphs: [
          "NexStatus does not sell personal data. Network requests go to Nextendo APIs to provide app functionality.",
        ],
      },
      {
        heading: "4. Logs",
        paragraphs: [
          "Error logs are written only when failures happen and stay on your SD card unless you choose to share them.",
        ],
      },
      {
        heading: "5. Data removal",
        list: [
          "Sign out in the app to clear active account use.",
          "Delete local config/data on Switch or clear app data / uninstall on Android.",
        ],
      },
      {
        heading: "6. Contact",
        paragraphs: [
          { before: "Questions and deletion requests: ", link: "GitHub Issues", href: ISSUES, after: "." },
        ],
      },
    ],
  },
}
