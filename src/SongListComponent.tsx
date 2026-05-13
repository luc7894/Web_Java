import type { Song } from './Song';


function SongListComponent({ songs, onSelect }: { songs: Song[], onSelect: (id: number) => void }) {
    return (
        <div>
            <h2>Lista pjesama</h2>
            <table>
                <thead>
                    <tr>
                        <th>Naziv</th>
                        <th>Izvođač</th>
                        <th>Album</th>
                        <th>Vrijeme pjesme</th>
                    </tr>
                </thead>
                <tbody>
                    {songs.map((songs, index) => (
                        <tr key={index} onClick={() => onSelect(index)}>
                            <td>{songs.name}</td>
                            <td>{songs.artist}</td>
                            <td>{songs.album}</td>
                            <td>{songs.timeDuration}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
}

export default SongListComponent;
