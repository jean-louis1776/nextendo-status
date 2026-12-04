import { useEffect, useState } from "react"

const REPO = "https://github.com/jean-louis1776/nextendo-status"
const ZIP = `${REPO}/releases/latest/download/nexstatus.zip`
const APK = `${REPO}/releases/latest/download/nexstatus.apk`

const features = [
  ["◉", "Server list", "Game icons, online or offline, and how many people are playing. Busiest games stay at the top."],
  ["▣", "Lobbies", "Sign in and open a game. Rooms, modes, places, and who is actually in them."],
  ["▢", "Overlay", "The same public counts from Ultrahand, without leaving the game you are already in."],
  ["▤", "Android", "The same list in your pocket, plus an about page with screenshots, developer, and release date."],
]

const shots = [
  ["/shots/android-games.png", "Games", false],
  ["/shots/android-lobbies.jpg", "Lobbies", false],
  ["/shots/android-about.jpg", "About a game", false],
  ["/shots/android-account.png", "Account", false],
  ["/shots/switch-servers.jpg", "Console · servers", true],
  ["/shots/switch-lobbies.jpg", "Console · lobbies", true],
  ["/shots/overlay-menu.jpg", "Ultrahand", true],
  ["/shots/overlay-servers.jpg", "Overlay · servers", true],
  ["/shots/overlay-lobbies.jpg", "Overlay · a lobby", true],
]

const setups = [
  {
    ver: "SWITCH 1.3.2",
    title: "Console",
    steps: [
      <>Download <b>nexstatus.zip</b> and extract it at the root of the SD card.</>,
      <>Open <b>nexstatus.nro</b> from the Homebrew Menu.</>,
      <>For the overlay, set Ultrahand <b>Overlay memory</b> to <b>8 MB</b>, then open NexStatus.</>,
    ],
  },
  {
    ver: "ANDROID 1.2.4",
    title: "Phone",
    steps: [
      <>Download <b>nexstatus.apk</b> from the same GitHub release.</>,
      <>Allow the install when Android asks. It is not on the Play Store.</>,
      <>The app checks GitHub itself and offers the next version when there is one.</>,
    ],
  },
]

export default function App() {
  const [fade, setFade] = useState(0)
  const [open, setOpen] = useState(null)
  const [shown, setShown] = useState(null)
  const [on, setOn] = useState(false)
  useEffect(() => {
    const onScroll = () => setFade(Math.min(1, window.scrollY / 90))
    onScroll()
    window.addEventListener("scroll", onScroll, { passive: true })
    return () => window.removeEventListener("scroll", onScroll)
  }, [])
  useEffect(() => {
    if (open == null) {
      setOn(false)
      const t = setTimeout(() => setShown(null), 240)
      return () => clearTimeout(t)
    }
    setShown(open)
    let inner = 0
    const frame = requestAnimationFrame(() => {
      inner = requestAnimationFrame(() => setOn(true))
    })
    return () => {
      cancelAnimationFrame(frame)
      cancelAnimationFrame(inner)
    }
  }, [open])
  useEffect(() => {
    if (shown == null) return
    const onKey = (e) => {
      if (e.key === "Escape") setOpen(null)
      if (open == null) return
      if (e.key === "ArrowRight") setOpen((i) => (i + 1) % shots.length)
      if (e.key === "ArrowLeft") setOpen((i) => (i - 1 + shots.length) % shots.length)
    }
    document.body.style.overflow = "hidden"
    window.addEventListener("keydown", onKey)
    return () => {
      document.body.style.overflow = ""
      window.removeEventListener("keydown", onKey)
    }
  }, [shown, open])
  const turn = (dir) => (e) => {
    e.stopPropagation()
    setOpen((i) => (i + dir + shots.length) % shots.length)
  }

  return (
    <>
    <div className="backdrop" aria-hidden="true">
      <span className="blob b1" />
      <span className="blob b2" />
      <span className="blob b3" />
    </div>
    <nav className="top" style={{ "--fade": fade }}>
      <div className="wrap bar">
        <a className="brand" href="#top"><i />NexStatus</a>
        <div className="links">
          <a href="#screens">Screens</a>
          <a href="#features">Features</a>
          <a href="#setup">Setup</a>
          <a href="#help">Help</a>
          <a href="#docs">Docs</a>
          <a className="git" href={REPO}>GitHub</a>
        </div>
      </div>
    </nav>
    <div className="wrap">
      <header className="hero" id="top">
        <div className="eyebrow">UNOFFICIAL HOMEBREW FOR NINTENDO SWITCH</div>
        <h1>See who's <span>online</span><br />on Nextendo</h1>
        <p className="lead">
          Which game servers are up, how many people are playing, and the lobbies once you sign in.
          On the console, in an overlay, and on your phone.
        </p>
        <div className="actions">
          <a className="btn solid" href={ZIP}>Download for Switch</a>
          <a className="btn ghost" href={APK}>Android app</a>
        </div>
        <p className="fine">Homebrew Menu · Ultrahand overlay, <b>8 MB</b> memory · Android 1.2.4</p>
      </header>

      <section id="screens">
        <h2>Screens</h2>
        <div className="phones">
          {shots.map(([src, label, wide], i) => !wide && (
            <figure key={src}>
              <button type="button" className="shot" aria-label={label} onClick={() => setOpen(i)}>
                <img src={src} alt={label} />
              </button>
              <figcaption>{label}</figcaption>
            </figure>
          ))}
        </div>
        <div className="consoles">
          {shots.map(([src, label, wide], i) => wide && (
            <figure key={src}>
              <button type="button" className="shot" aria-label={label} onClick={() => setOpen(i)}>
                <img src={src} alt={label} />
              </button>
              <figcaption>{label}</figcaption>
            </figure>
          ))}
        </div>
      </section>

      <section id="features">
        <h2>Features</h2>
        <div className="cards">
          {features.map(([mark, title, text]) => (
            <article className="card" key={title}>
              <div className="mark">{mark}</div>
              <h3>{title}</h3>
              <p>{text}</p>
            </article>
          ))}
        </div>
      </section>

      <section className="setup" id="setup">
        <h2>Setup</h2>
        <div className="cols">
          {setups.map((item) => (
            <article className="panel" key={item.title}>
              <div className="ver">{item.ver}</div>
              <h3>{item.title}</h3>
              <ol>
                {item.steps.map((step, i) => <li key={i}>{step}</li>)}
              </ol>
            </article>
          ))}
        </div>
      </section>

      <section className="help" id="help">
        <h2>Troubleshooting</h2>
        <p>
          A log is written only when a network call or the program itself fails. Each line is saved immediately, so a crash still keeps what happened up to that point.
        </p>
        <pre>sdmc:/config/nexstatus/logs/YYYY-MM-DD_HH-MM-SS.log</pre>
        <p>
          If the overlay will not open, set Ultrahand <b>Overlay memory</b> to <b>8 MB</b>. The 4 MB default is too small and can fail to load or crash Atmosphere.
        </p>
        <p>
          Copy the newest log from that folder onto a PC, then <a href={`${REPO}/issues/new`}>open a GitHub issue</a>. Paste the log in the report.
        </p>
      </section>

      <section className="docs" id="docs">
        <h2>Power user docs</h2>
        <div className="doc-grid">
          <article className="doc">
            <h3>Building from source</h3>
            <p>Switch needs devkitPro with <code>switch-dev</code>, <code>switch-sdl2</code>, <code>switch-sdl2_ttf</code>, <code>switch-libjpeg-turbo</code>, <code>switch-curl</code>, and <code>switch-mbedtls</code>.</p>
            <pre>{`make`}</pre>
            <p>That writes <code>nexstatus.zip</code> at the repo root. The phone app, from <code>android/</code>:</p>
            <pre>{`./gradlew :app:assembleRelease`}</pre>
          </article>
          <article className="doc">
            <h3>Project layout</h3>
            <pre className="tree">{`app/       Switch homebrew
overlay/   Ultrahand overlay
common/    config and the log
android/   phone app
site/      this page
.github/   release workflow`}</pre>
          </article>
          <article className="doc">
            <h3>CI</h3>
            <p>A tag like <code>v1.3.2</code> builds the Switch zip in a devkitPro container and the Android APK, then attaches both to the GitHub release.</p>
            <p>A push to <code>main</code> still builds. The release files are published from the tag.</p>
          </article>
        </div>
      </section>

    </div>
    <footer>
      <div className="wrap foot">
        <div>
          <a className="brand" href="#top"><i />NexStatus</a>
          <p>Who is online on Nextendo. On the console, in Ultrahand, and on Android.</p>
        </div>
        <div className="foot-links">
          <a href={REPO}>GitHub</a>
          <a href={`${REPO}/releases/latest`}>Releases</a>
          <a href="https://nextendo.network">Nextendo</a>
          <a href="/terms.html">Terms</a>
          <a href="/privacy.html">Privacy</a>
        </div>
      </div>
      <p className="legal">Not affiliated with Nintendo or Nextendo.</p>
    </footer>
    {shown != null && (
      <div className={on ? "light on" : "light"} role="dialog" aria-modal="true" aria-label={shots[shown][1]} onClick={() => setOpen(null)}>
        <button type="button" className="light-x" aria-label="Close" onClick={(e) => { e.stopPropagation(); setOpen(null) }}>×</button>
        <img
          src={shots[shown][0]}
          alt={shots[shown][1]}
          onClick={(e) => e.stopPropagation()}
          onTouchStart={(e) => { e.currentTarget.dataset.x = e.changedTouches[0].clientX }}
          onTouchEnd={(e) => {
            const dx = e.changedTouches[0].clientX - Number(e.currentTarget.dataset.x)
            if (dx > 48) turn(-1)(e)
            else if (dx < -48) turn(1)(e)
          }}
        />
        <div className="light-bar" onClick={(e) => e.stopPropagation()}>
          <button type="button" className="light-nav" aria-label="Previous" onClick={turn(-1)}>‹</button>
          <span>{shots[shown][1]}</span>
          <button type="button" className="light-nav" aria-label="Next" onClick={turn(1)}>›</button>
        </div>
      </div>
    )}
    </>
  )
}
