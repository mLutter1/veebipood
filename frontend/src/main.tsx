import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import App from './App.tsx'
import { BrowserRouter } from 'react-router-dom'

// Navigeerimiseks / Routemiseks /URLi vahetamiseks et näha teistsugust Htmli:
// 1. npm i react-router-dom --> Paneb sobilikud koodilõigud node_modules
// 2. BrowserRouter ümber App komponendi --> annab võimekuse app.jsxis kasutada <Link> ja <Route>
// 3. App.jsxis URLi ja HTMLi vahelisi seoseid

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <BrowserRouter>
        <App />
    </BrowserRouter>
  </StrictMode>,
)
