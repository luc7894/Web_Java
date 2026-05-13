import type { Playlist } from './Playlist';


function PlaylistListComponent({ playlists, onSelect }: { playlists: Playlist[], onSelect: (id: number) => void }) {
    return (
        <div>
            <h2>Playlist Lista</h2>
            <table>
                <thead>
                    <tr>
                        <th>Naziv</th>
                        <th>Žanr</th>
                        <th>Raspoloženje</th>
                    </tr>
                </thead>
                <tbody>
                    {playlists.map((playlist, index) => (
                        <tr key={index} onClick={() => onSelect(index)}>
                            <td>{playlist.title}</td>
                            <td>{playlist.genre}</td>
                            <td>{playlist.mood}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

export default PlaylistListComponent;

/*
ovaj key se koristi da react zna o kojem elemntu u listi se nalazi -> dio sintakse moram znat
*/