import { useState } from "react";
import MovieForm from "./components/MovieForm";
import MovieList from "./components/MovieList";
import CountdownButton from "./components/CountdownButton";
import "./App.css";
import SuccessPage from "./components/SuccessPage";
import { Link } from "react-router-dom";
import { Routes, Route } from 'react-router-dom'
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
    <>
    <Routes>
      
      <Route path="/about" element={<SuccessPage />} />
    </Routes>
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
     <Link to="/about"><CountdownButton initialSeconds={10} onCompleteMessage="Watch this now" /></Link>
      <Link to="/about"><CountdownButton initialSeconds={5} onCompleteMessage="Watch this now" /></Link>
      <Link to="/about"><CountdownButton initialSeconds={15} onCompleteMessage="Watch this now" /></Link>
    </div>

    </>
  );
}

export default App;
