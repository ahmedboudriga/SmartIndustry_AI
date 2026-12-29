import { useEffect, useState } from 'react'

const API = 'http://localhost:9090/api/machines'
const STATUTS = ['DISPONIBLE', 'EN_PANNE', 'EN_MAINTENANCE']
const VIDE = { code: '', nom: '', type: '', localisation: '', statut: 'DISPONIBLE', dateInstallation: '' }
const CHAMPS = [['code', 'Code (ex : M05)'], ['nom', 'Nom'], ['type', 'Type'], ['localisation', 'Localisation']]

export default function Gestion() {
    const [machines, setMachines] = useState([])
    const [form, setForm] = useState(VIDE)
    const [editionId, setEditionId] = useState(null)
    const [erreur, setErreur] = useState('')

    async function appeler(url, options) {
        const res = await fetch(url, options)
        if (!res.ok) throw new Error(`HTTP ${res.status}`)
        return res.status === 204 ? null : res.json()
    }

    async function charger() {
        try {
            setMachines(await appeler(API))
        } catch (e) {
            setErreur(`Chargement impossible (${e.message}).`)
        }
    }

    useEffect(() => { charger() }, [])

    function annuler() {
        setForm(VIDE)
        setEditionId(null)
    }

    async function enregistrer(e) {
        e.preventDefault()
        setErreur('')
        try {
            await appeler(editionId ? `${API}/${editionId}` : API, {
                method: editionId ? 'PUT' : 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ ...form, dateInstallation: form.dateInstallation || null }),
            })
            annuler()
            await charger()
        } catch (e) {
            setErreur(`Enregistrement refusé (${e.message}). Vérifiez que le code n'existe pas déjà.`)
        }
    }

    async function supprimer(m) {
        if (!window.confirm(`Supprimer ${m.code} ? Ses interventions, pannes et pièces seront aussi supprimées.`)) return
        setErreur('')
        try {
            await appeler(`${API}/${m.id}`, { method: 'DELETE' })
            if (editionId === m.id) annuler()
            await charger()
        } catch (e) {
            setErreur(`Suppression impossible (${e.message}).`)
        }
    }

    function modifier(m) {
        const { id, ...champs } = m
        setEditionId(id)
        setForm({ ...VIDE, ...champs, dateInstallation: champs.dateInstallation ?? '' })
    }

    const changer = (cle) => (e) => setForm({ ...form, [cle]: e.target.value })

    return (
        <div className="gestion">
            <form onSubmit={enregistrer}>
                {CHAMPS.map(([cle, libelle]) => (
                    <input key={cle} placeholder={libelle} value={form[cle] ?? ''} onChange={changer(cle)} required />
                ))}
                <select value={form.statut} onChange={changer('statut')}>
                    {STATUTS.map(s => <option key={s}>{s}</option>)}
                </select>
                <input type="date" value={form.dateInstallation} onChange={changer('dateInstallation')} />
                <button type="submit">{editionId ? 'Enregistrer' : 'Ajouter'}</button>
                {editionId && <button type="button" onClick={annuler}>Annuler</button>}
            </form>

            {erreur && <p className="erreur">{erreur}</p>}

            <table>
                <thead>
                <tr><th>Code</th><th>Nom</th><th>Type</th><th>Localisation</th><th>Statut</th><th>Installation</th><th>Actions</th></tr>
                </thead>
                <tbody>
                {machines.map(m => (
                    <tr key={m.id}>
                        <td>{m.code}</td><td>{m.nom}</td><td>{m.type}</td><td>{m.localisation}</td>
                        <td>{m.statut}</td><td>{m.dateInstallation}</td>
                        <td>
                            <button onClick={() => modifier(m)}>Modifier</button>
                            <button onClick={() => supprimer(m)}>Supprimer</button>
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>
        </div>
    )
}