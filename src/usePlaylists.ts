import { useState, useEffect } from 'react';
import type { Playlist } from './Playlist';
import { mockPlaylists } from './mockPlaylistData';



const usePlaylists = () => {
    const [data, setData] = useState<Playlist[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        setTimeout(() => {
            try {
                setData(mockPlaylists);
                setLoading(false);
            } catch (e) {
                setError("Greška pri dohvatu podataka");
                setLoading(false);
            }
        }, 1000);
    }, []);

    return { data, loading, error };
};

export default usePlaylists;

/*
data je trenutno
setData se koristi da promijenimo(gfunkcija)
useState se poziva jednom i kaze da se promijeni neka varijabla i osvjezi na ekranu, pamti vrijednost

*/