import { useState } from "react";

function MovieForm({ addMovie }) {
  const [name, setName] = useState("");
  const [rating, setRating] = useState(5);

  const handleSubmit = () => {
    if (name.trim() === "") {
      alert("Movie name cannot be empty");
      return;
    }

    addMovie({
      id: Date.now(),
      name,
      rating
    });

    setName("");
    setRating(5);
  };

  return (
    <div className="form">
      <input
        placeholder="Enter movie name..."
        value={name}
        onChange={(e) => setName(e.target.value)}
      />

      <select value={rating} onChange={(e) => setRating(e.target.value)}>
        {[1,2,3,4,5].map((r) => (
          <option key={r} value={r}>{r} stars</option>
        ))}
      </select>

      <button onClick={handleSubmit}>Add to Watchlist</button>
    </div>
  );
}

export default MovieForm;
