
import type { Song } from './Song';

function SongDetailComponent({ selectedSongId, songs }: { selectedSongId: number | null, songs: Song[] }) {

    if (selectedSongId === null) {
        return <p>Klikni na redak tablice za prikaz detalja!</p>;
    }

    const song = songs[selectedSongId];

    return (
        <div className="detalji">
            <h2>Detalji pjesme</h2>
            <p><strong>Ime:</strong> {song.name}</p>
            <p><strong>Izvođač:</strong> {song.artist}</p>
            <p><strong>Album:</strong> {song.album}</p>
            <p><strong>Duljina pjesme:</strong> {song.timeDuration}</p>
            <p><strong>Ocjena:</strong> {song.rating}</p>
        </div>
    );
}

export default SongDetailComponent;