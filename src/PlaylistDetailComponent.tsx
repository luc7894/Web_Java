
import type { Playlist } from './Playlist';

function PlaylistDetailComponent({ selectedPlaylistId, playlists }: { selectedPlaylistId: number | null, playlists: Playlist[] }) {

    if (selectedPlaylistId === null) {
        return <p>Klikni na redak tablice za prikaz detalja!</p>;
    }

    const playlist = playlists[selectedPlaylistId];

    return (
        <div className="detalji">
            <h2>Detalji Playlistа</h2>
            <p><strong>Naziv:</strong> {playlist.title}</p>
            <p><strong>Žanr:</strong> {playlist.genre}</p>
            <p><strong>Raspoloženje:</strong> {playlist.mood}</p>
            <p><strong>Broj pjesama:</strong> {playlist.songCount}</p>
            <p><strong>Prosječna ocjena:</strong> {playlist.averageRating}</p>
        </div>
    );
}

export default PlaylistDetailComponent;