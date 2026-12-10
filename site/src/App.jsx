import { useEffect, useRef, useState } from "react"
import { APK, ISSUES, REPO, ZIP, features, shots } from "./content.js"

const FADE_DISTANCE = 90
const LIGHTBOX_MS = 220

function useHeaderFade() {
  const [fade, setFade] = useState(0)
  useEffect(() => {
    const onScroll = () => setFade(Math.min(1, window.scrollY / FADE_DISTANCE))
    onScroll()
    window.addEventListener("scroll", onScroll, { passive: true })
    return () => window.removeEventListener("scroll", onScroll)
  }, [])
  return fade
}

function useLightbox(count) {
  const [open, setOpen] = useState(null)
  const [shown, setShown] = useState(null)
  const [visible, setVisible] = useState(false)

  useEffect(() => {
    if (open == null) {
      setVisible(false)
      const timer = setTimeout(() => setShown(null), LIGHTBOX_MS)
      return () => clearTimeout(timer)
    }
    setShown(open)
    let inner = 0
    const frame = requestAnimationFrame(() => {
      inner = requestAnimationFrame(() => setVisible(true))
    })
    return () => {
      cancelAnimationFrame(frame)
      cancelAnimationFrame(inner)
    }
  }, [open])

  useEffect(() => {
    if (shown == null) return undefined
    const onKey = (event) => {
      if (event.key === "Escape") setOpen(null)
      if (open == null) return
      if (event.key === "ArrowRight") setOpen((current) => (current + 1) % count)
      if (event.key === "ArrowLeft") setOpen((current) => (current - 1 + count) % count)
    }
    document.body.style.overflow = "hidden"
    window.addEventListener("keydown", onKey)
    return () => {
      document.body.style.overflow = ""
      window.removeEventListener("keydown", onKey)
    }
  }, [shown, open, count])

  const step = (direction) => (event) => {
    event.stopPropagation()
    setOpen((current) => (current + direction + count) % count)
  }

  return { shown, visible, open: setOpen, close: () => setOpen(null), step }
}

function Backdrop() {
  return (
    <div className="backdrop" aria-hidden="true">
      <span className="blob b1" />
      <span className="blob b2" />
      <span className="blob b3" />
    </div>
  )
}

function Brand({ href = "#top" }) {
  return (
    <a className="brand" href={href}>
      <i />
      NexStatus
    </a>
  )
}

function Nav({ fade }) {
  return (
    <nav className="top" style={{ "--fade": fade }}>
      <div className="wrap bar">
        <Brand />
        {/*<div className="links">*/}
        {/*  <a href="#screens">Screens</a>*/}
        {/*  <a href="#features">Features</a>*/}
        {/*  <a href="#setup">Setup</a>*/}
        {/*  <a href="#help">Help</a>*/}
        {/*  <a href="#docs">Docs</a>*/}
        {/*  <a className="git" href={REPO}>GitHub</a>*/}
        {/*</div>*/}
      </div>
    </nav>
  )
}

function Hero() {
  return (
    <header className="hero" id="top">
      <div className="eyebrow">UNOFFICIAL HOMEBREW FOR NINTENDO SWITCH</div>
      <h1>
        See who's <span>online</span>
        <br />
        on Nextendo
      </h1>
      <p className="lead">
        Which game servers are up, how many people are playing, and the lobbies once you sign in.
        On the console, in an overlay, and on your phone.
      </p>
      {/*<div className="actions">*/}
      {/*  <a className="btn solid" href={ZIP}>Download for Switch</a>*/}
      {/*  <a className="btn ghost" href={APK}>Android app</a>*/}
      {/*</div>*/}
      <p className="fine">
        Homebrew Menu · Ultrahand overlay, <b>8 MB</b> memory · Android 1.2.5
      </p>
    </header>
  )
}

function Closed(){
  return(
    <section className="closed" id="closed">
      <h2>Project is closed...</h2>
      <p className="lead">
        The Nextendo network has officially shut down. As a result, <b className="white_bold">NexStatus development has come to an end.</b>
        <br/><br/>
        NexStatus was created as an independent project for the Nintendo Switch community, allowing players to check game server statuses, view online players, discover lobbies, and connect with others across the Nextendo network.
        <br/><br/>
        With Nextendo no longer operating, the project has lost the platform it was built around. Therefore, no further updates, new features, or maintenance will be provided.
        <br/><br/>
        The NexStatus GitHub repository will also be moved to private access, and the project will no longer be publicly developed or maintained.
        <br/><br/>
        I'd like to sincerely thank everyone who used NexStatus, shared it with others, reported bugs, and supported its development. What started as a small idea became my first major open-source project for Nintendo Switch and Android.
        <br/><br/>
        I'm grateful that so many of you became part of this journey.
        <br/><br/>
        <b className="white_bold">Thank you for being part of NexStatus. ❤️</b>
        <br/><br/>
        <span className="fine fine_closed">End of development. End of an era.</span>
      </p>
    </section>
  )
}

function Shot({ shot, onOpen }) {
  return (
    <figure>
      <button type="button" className="shot" aria-label={shot.label} onClick={onOpen}>
        <img src={shot.src} alt={shot.label} />
      </button>
      <figcaption>{shot.label}</figcaption>
    </figure>
  )
}

function Screens({ onOpen }) {
  return (
    <section id="screens">
      <h2>Screens</h2>
      <div className="phones">
        {shots.map((shot, index) => !shot.wide && (
          <Shot key={shot.src} shot={shot} onOpen={() => onOpen(index)} />
        ))}
      </div>
      <div className="consoles">
        {shots.map((shot, index) => shot.wide && (
          <Shot key={shot.src} shot={shot} onOpen={() => onOpen(index)} />
        ))}
      </div>
    </section>
  )
}

function Features() {
  return (
    <section id="features">
      <h2>Features</h2>
      <div className="cards">
        {features.map((feature) => (
          <article className="glass card" key={feature.title}>
            <div className="mark">{feature.mark}</div>
            <h3>{feature.title}</h3>
            <p>{feature.text}</p>
          </article>
        ))}
      </div>
    </section>
  )
}

function Setup() {
  return (
    <section className="setup" id="setup">
      <h2>Setup</h2>
      <div className="cols">
        <article className="glass panel">
          <div className="ver">SWITCH 1.3.2</div>
          <h3>Console</h3>
          <ol>
            <li>Download <b>nexstatus.zip</b> and extract it at the root of the SD card.</li>
            <li>Open <b>nexstatus.nro</b> from the Homebrew Menu.</li>
            <li>For the overlay, set Ultrahand <b>Overlay memory</b> to <b>8 MB</b>, then open NexStatus.</li>
          </ol>
        </article>
        <article className="glass panel">
          <div className="ver">ANDROID 1.2.5</div>
          <h3>Phone</h3>
          <ol>
            <li>Download <b>nexstatus.apk</b> from the same GitHub release.</li>
            <li>Allow the install when Android asks. It is not on the Play Store.</li>
            <li>The app checks GitHub itself and offers the next version when there is one.</li>
          </ol>
        </article>
      </div>
    </section>
  )
}

function Help() {
  return (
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
        Copy the newest log from that folder onto a PC, then <a href={`${ISSUES}/new`}>open a GitHub issue</a>. Paste the log in the report.
      </p>
    </section>
  )
}

function Docs() {
  return (
    <section className="docs" id="docs">
      <h2>Power user docs</h2>
      <div className="doc-grid">
        <article className="glass doc">
          <h3>Building from source</h3>
          <p>
            Switch needs devkitPro with <code>switch-dev</code>, <code>switch-sdl2</code>, <code>switch-sdl2_ttf</code>, <code>switch-libjpeg-turbo</code>, <code>switch-curl</code>, and <code>switch-mbedtls</code>.
          </p>
          <pre>make</pre>
          <p>
            That writes <code>nexstatus.zip</code> at the repo root. The phone app, from <code>android/</code>:
          </p>
          <pre>./gradlew :app:assembleRelease</pre>
        </article>
        <article className="glass doc">
          <h3>Project layout</h3>
          <pre className="tree">{`app/       Switch homebrew
overlay/   Ultrahand overlay
common/    config and the log
android/   phone app
site/      this page
.github/   release workflow`}</pre>
        </article>
        <article className="glass doc">
          <h3>CI</h3>
          <p>
            A tag like <code>v1.3.2</code> builds the Switch zip in a devkitPro container and the Android APK, then attaches both to the GitHub release.
          </p>
          <p>A push to <code>main</code> still builds. The release files are published from the tag.</p>
        </article>
      </div>
    </section>
  )
}

function Footer() {
  return (
    <footer>
      <div className="wrap foot">
        <div>
          <Brand href="/" />
          <p>Who is online on Nextendo. On the console, in Ultrahand, and on Android.</p>
        </div>
        {/*<div className="foot-links">*/}
        {/*  <a href={REPO}>GitHub</a>*/}
        {/*  <a href={`${REPO}/releases/latest`}>Releases</a>*/}
        {/*  <a href="https://nextendo.network">Nextendo</a>*/}
        {/*  <a href="/terms">Terms</a>*/}
        {/*  <a href="/privacy">Privacy</a>*/}
        {/*</div>*/}
      </div>
      <p className="disclaimer">Not affiliated with Nintendo or Nextendo.</p>
    </footer>
  )
}

function Lightbox({ shown, visible, close, step }) {
  const startX = useRef(0)
  if (shown == null) return null
  const shot = shots[shown]
  const onTouchEnd = (event) => {
    const delta = event.changedTouches[0].clientX - startX.current
    if (delta > 48) step(-1)(event)
    else if (delta < -48) step(1)(event)
  }
  return (
    <div
      className={visible ? "light on" : "light"}
      role="dialog"
      aria-modal="true"
      aria-label={shot.label}
      onClick={close}
    >
      <button type="button" className="light-x" aria-label="Close" onClick={close}>×</button>
      <img
        src={shot.src}
        alt={shot.label}
        onClick={(event) => event.stopPropagation()}
        onTouchStart={(event) => { startX.current = event.changedTouches[0].clientX }}
        onTouchEnd={onTouchEnd}
      />
      <div className="light-bar" onClick={(event) => event.stopPropagation()}>
        <button type="button" className="light-nav" aria-label="Previous" onClick={step(-1)}>‹</button>
        <span>{shot.label}</span>
        <button type="button" className="light-nav" aria-label="Next" onClick={step(1)}>›</button>
      </div>
    </div>
  )
}

export default function App() {
  const fade = useHeaderFade()
  const lightbox = useLightbox(shots.length)
  return (
    <>
      <Backdrop />
      <Nav fade={fade} />
      <main className="wrap">
        <Hero />
        {/*<Screens onOpen={lightbox.open} />*/}
        {/*<Features />*/}
        {/*<Setup />*/}
        {/*<Help />*/}
        {/*<Docs />*/}
        <Closed/>
      </main>
      <Footer />
      <Lightbox
        shown={lightbox.shown}
        visible={lightbox.visible}
        close={lightbox.close}
        step={lightbox.step}
      />
    </>
  )
}
