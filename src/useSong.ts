import { useState, useEffect } from 'react';
import type { Song } from './Song';
import { mockSong } from './mockSongData';



const useSong = () => {
    const [data, setData] = useState<Song[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [error, setError] = useState<string | null>(null);

    useEffect(() => {
        setTimeout(() => {
            try {
                setData(mockSong);
                setLoading(false);
            } catch (e) {
                setError("Greška pri dohvatu podataka");
                setLoading(false);
            }
        }, 1000);
    }, []);

    return { data, loading, error };
};

export default useSong;