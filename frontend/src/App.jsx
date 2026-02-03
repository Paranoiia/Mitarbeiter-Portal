import {useState, useEffect} from 'react'

function MitarbeiterEintrag({ m, amFeuern, amAuswaehlen, istAusgewaehlt }) {
    return (<div style={{display: 'flex', gap: '10px', flexWrap: 'wrap'}}>
            {personal.map(m => (
                <div key={m.name} style={{border: '1px solid #ccc', padding: '10px', borderRadius: '8px'}}>
                    <strong onClick={() => istAusgewaehlt ? amAuswaehlen(null): amAuswaehlen(m.name)}>{m.name}</strong>
                    { istAusgewaehlt && (<span> dieser Entwickler ist spezialist für {m.progSprache} </span>)}
                    <p>{m.monatsGehalt} €</p>
                    <button onClick={() => amFeuern(m.name)}>
                        Mitarbeiter entlassen
                    </button>
                </div>
            ))}
        </div>
        // Hier soll später der HTML-Code für EINE Karte rein
    );
}

function App() {
    const [personal, setPersonal] = useState([]);
    const [name, setName] = useState("");
    const [gehalt, setGehalt] = useState("");
    const [ausgewaehlt, setAusgewaehlt] = useState(null);

    // 1. Daten laden
    const laden = () => {
        fetch("http://localhost:8080/alle-mitarbeiter")
            .then(res => res.json())
            .then(data => setPersonal(data));
    };

    useEffect(() => {
        laden();
    }, []);

    // 2. Mitarbeiter speichern
    const speichern = (e) => {
        e.preventDefault();
        fetch(`http://localhost:8080/neuer-Entwickler?name=${name}&monatsGehalt=${gehalt}&progSprache=Java`)
            .then(() => {
                laden(); // Liste neu laden, damit der Neue erscheint
                setName(""); // Eingabefeld leeren
                setGehalt("");
            });
    }; // <--- Hier war eine Klammer falsch gesetzt

    // 3. Mitarbeiter feuern
    const feuern = (nameVomKollegen) => {
        // Wir schicken einen "Brief" an das Backend
        fetch(`http://localhost:8080/feuern?name=${nameVomKollegen}`)
            .then(() => {
                // Wenn der Server fertig ist, rufen wir unsere 'laden' Funktion auf
                laden();
            });
    };

    return (
        <div style={{padding: '20px', fontFamily: 'sans-serif'}}>
            <h1>Mitarbeiter Portal</h1>

            <form onSubmit={speichern} style={{marginBottom: '20px'}}>
                <input placeholder="Name" value={name} onChange={e => setName(e.target.value)}/>
                <input placeholder="Gehalt" type="number" value={gehalt} onChange={e => setGehalt(e.target.value)}/>
                <button type="submit">Einstellen</button>
            </form>

            <div style={{display: 'flex', gap: '10px', flexWrap: 'wrap'}}>
                {personal.map(m => (
                    <div key={m.name} style={{border: '1px solid #ccc', padding: '10px', borderRadius: '8px'}}>
                        <strong onClick={() => ausgewaehlt == m.name ? setAusgewaehlt(null): setAusgewaehlt(m.name)}>{m.name}</strong>
                        { ausgewaehlt === m.name && (<span> dieser Entwickler ist spezialist für {m.progSprache} </span>)}
                        <p>{m.monatsGehalt} €</p>
                        <button onClick={() => feuern(m.name)}>
                            Mitarbeiter entlassen
                        </button>
                    </div>
                ))}
            </div>
        </div>
    )
}

export default App