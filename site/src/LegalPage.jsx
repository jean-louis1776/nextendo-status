const REPO = "https://github.com/jean-louis1776/nextendo-status"

const PAGES = {
  terms: {
    title: "Terms of Use",
    date: "2026-12-05",
    sections: [
      {
        h: "1. Project status",
        body: [
          "NexStatus is an unofficial community project and is not affiliated with Nintendo or Nextendo.",
        ],
      },
      {
        h: "2. Service scope",
        body: [
          "NexStatus displays public server/player counts and, after sign-in, account-related data provided by Nextendo APIs.",
        ],
      },
      {
        h: "3. No warranty",
        body: [
          "The app and this site are provided as is, without warranties of availability, compatibility, or uninterrupted operation.",
        ],
      },
      {
        h: "4. Acceptable use",
        list: [
          "Use the software only for lawful purposes.",
          "Do not abuse the API, scrape aggressively, or interfere with service operation.",
          "Do not attempt to bypass platform or account restrictions.",
        ],
      },
      {
        h: "5. Contact",
        body: ["For issues and requests, use GitHub Issues."],
      },
    ],
  },
  privacy: {
    title: "Privacy Policy",
    date: "2026-12-05",
    sections: [
      {
        h: "1. Data we process",
        list: [
          "Public Nextendo server data (counts, status, lobby/player lists where available).",
          "Nextendo OAuth tokens needed for sign-in features.",
          "Local settings, such as language and music toggle.",
        ],
      },
      {
        h: "2. Storage location",
        body: ["Data is stored locally on your device:"],
        list: [
          "Switch: sdmc:/config/nexstatus/config.ini",
          "Android: app-private storage managed by Android",
        ],
      },
      {
        h: "3. Sharing",
        body: ["NexStatus does not sell personal data. Network requests go to Nextendo APIs to provide app functionality."],
      },
      {
        h: "4. Logs",
        body: ["Error logs are written only when failures happen and stay on your SD card unless you choose to share them."],
      },
      {
        h: "5. Data removal",
        list: [
          "Sign out in the app to clear active account use.",
          "Delete local config/data on Switch or clear app data / uninstall on Android.",
        ],
      },
      {
        h: "6. Contact",
        body: ["Questions and deletion requests: GitHub Issues."],
      },
    ],
  },
}

export default function LegalPage({ kind }) {
  const page = PAGES[kind] || PAGES.terms
  const withIssueLink = (line) => {
    const key = "GitHub Issues"
    const at = line.indexOf(key)
    if (at < 0) return line
    return (
      <>
        {line.slice(0, at)}
        <a className="legal-issues" href={`${REPO}/issues`}>{key}</a>
        {line.slice(at + key.length)}
      </>
    )
  }
  return (
    <>
      <div className="backdrop" aria-hidden="true">
        <span className="blob b1" />
        <span className="blob b2" />
        <span className="blob b3" />
      </div>
      <main className="legal-wrap">
        <div className="legal-top">
          <a className="brand" href="/"><i />NexStatus</a>
          <a className="back" href="/">Back to home</a>
        </div>
        <section className="legal-card">
          <h1>{page.title}</h1>
          <p className="legal-date">Last updated: {page.date}</p>
          {page.sections.map((s) => (
            <section key={s.h} className="legal-section">
              <h2>{s.h}</h2>
              {s.body?.map((line) => (
                <p key={line} className={line.includes("GitHub Issues") ? "legal-callout" : undefined}>
                  {withIssueLink(line)}
                </p>
              ))}
              {s.list && (
                <ul>
                  {s.list.map((x) => <li key={x}>{x}</li>)}
                </ul>
              )}
            </section>
          ))}
        </section>
      </main>
    </>
  )
}
