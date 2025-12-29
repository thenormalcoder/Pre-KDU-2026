function MovieItem({ movie, deleteMovie }) {
  return (
    <div className="movie">
      <div>
        <strong>{movie.name}</strong>
        <div>{"⭐".repeat(movie.rating)}</div>
      </div>
      <button onClick={() => deleteMovie(movie.id)}>🗑</button>
    </div>
  );
}

export default MovieItem;
