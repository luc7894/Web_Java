import { useState } from 'react'
import usePlaylists from './usePlaylists'
import PlaylistDetailComponent from './PlaylistDetailComponent';
import PlaylistListComponent from './PlaylistListComponent';
import SongListComponent from './SongListComponent';
import useSong from './useSong'
import SongDetailComponent from './SongDetailComponent';
import './App.css'



function App() {
  const [selectedPlaylistId, setSelectedPlaylistId] = useState<number | null>(null);
    const { data, loading, error } = usePlaylists();


    const [selectedSongId, setSelectedSongId] = useState<number | null>(null);
    const { data: songs, loading: songsLoading, error: songsError } = useSong();

  if (loading || songsLoading) {
    return <p>Učitavam...</p>;
    }

   if (error || songsError) {
    return <p>Greška!</p>;
    }

    return (
        <div>
            <h1>Spotlist App</h1>
            <PlaylistListComponent
                playlists={data}
                onSelect={setSelectedPlaylistId}
            />
            <br></br>
             <br></br>
            <PlaylistDetailComponent
                selectedPlaylistId={selectedPlaylistId}
                playlists={data}
            />
             <br></br>
            <SongListComponent
                songs={songs}
                onSelect={setSelectedSongId}
            />

             <SongDetailComponent
                selectedSongId={selectedSongId}
                songs={songs}
            />
        </div>
    );
}

export default App
