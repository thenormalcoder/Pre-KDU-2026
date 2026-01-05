function MovieItem({ movie, deleteMovie }) {
  return (
    <div className="movie">
      <div>
        <div>{movie.name}</div>
        <div>{"⭐".repeat(movie.rating)}</div>
      </div>
      <button onClick={() => deleteMovie(movie.id)}>🗑</button>
    </div>
  );
}

export default MovieItem;
