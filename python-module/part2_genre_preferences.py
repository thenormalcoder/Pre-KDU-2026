print("Enter 10 genres (press Enter after each):")

genres_list = []
for i in range(10):
    g = input().strip()
    if g == "":
        print("Empty input not allowed. Try again.")
        i -= 1
        continue
    genres_list.append(g)


genres_set = set(genres_list)


genre_counts = {}
for g in genres_list:
    genre_counts[g] = genre_counts.get(g, 0) + 1

print("\nList:", genres_list)
print("\nSet:", genres_set)
print("\nDictionary:", genre_counts)
