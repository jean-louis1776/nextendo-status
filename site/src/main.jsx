import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.jsx'
import LegalPage from './LegalPage.jsx'

const path = window.location.pathname.replace(/\/+$/, "") || "/"
const route =
  path === "/terms" || path === "/terms.html" ? <LegalPage kind="terms" /> :
  path === "/privacy" || path === "/privacy.html" ? <LegalPage kind="privacy" /> :
  <App />

createRoot(document.getElementById('root')).render(
  <StrictMode>
    {route}
  </StrictMode>,
)
