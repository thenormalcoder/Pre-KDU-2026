filename = 'watchlist.csv'

with open(filename, "r") as f:
    content = f.read()

movies = [m.strip() for m in content.split(",") if m.strip()]

# Count occurrences
counts = {}
for m in movies:
    counts[m] = counts.get(m, 0) + 1

# Sort by frequency (descending)
sorted_items = sorted(counts.items(), key=lambda x: x[1], reverse=True)

print("Top 3 watched movies:")
for i in range(min(3, len(sorted_items))):
    movie, count = sorted_items[i]
    print(f"{i+1}. {movie} -> {count}")
