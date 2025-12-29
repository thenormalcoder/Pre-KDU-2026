import { useState } from "react";
import MovieForm from "./components/MovieForm";
import MovieList from "./components/MovieList";
import "./App.css";

function App() {
  const [movies, setMovies] = useState([]);
  const [search, setSearch] = useState("");

  const addMovie = (movie) => {
    setMovies([...movies, movie]);
  };

  const deleteMovie = (id) => {
    setMovies(movies.filter((m) => m.id !== id));
  };

  const clearAll = () => {
    setMovies([]);
  };

  const filteredMovies = movies.filter((m) =>
    m.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="app">
      <h1>🎬 Movie Watchlist</h1>

      <MovieForm addMovie={addMovie} />

      <input
        className="search"
        placeholder="Search movies..."
        value={search}
        onChange={(e) => setSearch(e.target.value)}
      />

      <p>Movies in Watchlist: {movies.length}</p>

      {movies.length > 0 && (
        <button className="clear" onClick={clearAll}>
          Clear All
        </button>
      )}

      <MovieList movies={filteredMovies} deleteMovie={deleteMovie} />

      {filteredMovies.length === 0 && movies.length > 0 && (
        <p>No movies found. Try a different search!</p>
      )}

      {movies.length === 0 && (
        <p>Your watchlist is empty. Add your first movie!</p>
      )}
    </div>
  );
}

export default App;
