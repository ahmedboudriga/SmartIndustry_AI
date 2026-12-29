import { useState } from 'react'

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
          {onglet === 'chat' ? <p>Chat IA (à venir)</p> : <p>Gestion (à venir)</p>}
        </main>
      </div>
  )
}