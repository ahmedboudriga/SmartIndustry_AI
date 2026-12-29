import { useEffect, useRef, useState } from 'react'
import ReactMarkdown from 'react-markdown'

const API = 'http://localhost:8080/api/chat'
const EXEMPLES = [
    'Quelles machines sont en panne ?',
    'Que signifie le code erreur E102 ?',
    'Propose un diagnostic pour la panne de M01',
]

export default function Chat() {
    const [messages, setMessages] = useState([])
    const [saisie, setSaisie] = useState('')
    const [chargement, setChargement] = useState(false)
    const [conversationId, setConversationId] = useState(() => crypto.randomUUID())
    const fin = useRef(null)

    useEffect(() => {
        fin.current?.scrollIntoView({ behavior: 'smooth', block: 'nearest' })
    }, [messages, chargement])

    async function envoyer(texte) {
        const message = texte.trim()
        if (!message || chargement) return
        setMessages(m => [...m, { auteur: 'user', texte: message }])
        setSaisie('')
        setChargement(true)
        try {
            const res = await fetch(API, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ message, conversationId }),
            })
            if (!res.ok) throw new Error(`HTTP ${res.status}`)
            const data = await res.json()
            setMessages(m => [...m, { auteur: 'agent', texte: data.reply }])
        } catch (e) {
            setMessages(m => [...m, { auteur: 'erreur', texte: `L'agent ne répond pas (${e.message}). Vérifiez le serveur puis réessayez.` }])
        } finally {
            setChargement(false)
        }
    }

    function nouvelleConversation() {
        setMessages([])
        setConversationId(crypto.randomUUID())
    }

    return (
        <div className="chat">
            <button className="lien" onClick={nouvelleConversation} disabled={chargement}>
                Nouvelle conversation
            </button>

            <div className="fil">
                {messages.length === 0 && (
                    <div className="exemples">
                        {EXEMPLES.map(q => (
                            <button key={q} onClick={() => envoyer(q)}>{q}</button>
                        ))}
                    </div>
                )}
                {messages.map((m, i) => (
                    <div key={i} className={`bulle ${m.auteur}`}>
                        <ReactMarkdown>{m.texte}</ReactMarkdown>
                    </div>
                ))}
                {chargement && <div className="bulle agent">L'agent réfléchit…</div>}
                <div ref={fin} />
            </div>

            <div className="saisie">
                <input
                    value={saisie}
                    onChange={e => setSaisie(e.target.value)}
                    onKeyDown={e => e.key === 'Enter' && envoyer(saisie)}
                    placeholder="Posez votre question…"
                />
                <button onClick={() => envoyer(saisie)} disabled={chargement || !saisie.trim()}>Envoyer</button>
            </div>
        </div>
    )
}