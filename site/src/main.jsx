import { StrictMode } from "react"
import { createRoot } from "react-dom/client"
import App from "./App.jsx"
import Legal from "./Legal.jsx"
import "./index.css"

function Page() {
  const path = window.location.pathname.replace(/\/+$/, "") || "/"
  if (path === "/terms" || path === "/terms.html") return <Legal kind="terms" />
  if (path === "/privacy" || path === "/privacy.html") return <Legal kind="privacy" />
  return <App />
}

createRoot(document.getElementById("root")).render(
  <StrictMode>
    <Page />
  </StrictMode>,
)
