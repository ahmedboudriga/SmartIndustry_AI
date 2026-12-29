import { useState } from 'react'
import Chat from './components/Chat.jsx'
import Gestion from './components/Gestion.jsx'
export default function App() {
  const [onglet, setOnglet] = useState('chat')

  return (
      <div className="app">
        <header>
          <h1>SmartIndustry AI</h1>
          <nav>
            <button className={onglet === 'chat' ? 'actif' : ''} onClick={() => setOnglet('chat')}>
              Chat IA
            </button>
            <button className={onglet === 'gestion' ? 'actif' : ''} onClick={() => setOnglet('gestion')}>
              Gestion
            </button>
          </nav>
        </header>
        <main>
            <div hidden={onglet !== 'chat'}><Chat /></div>
            {onglet === 'gestion' && <Gestion />}
        </main>
      </div>
  )
}