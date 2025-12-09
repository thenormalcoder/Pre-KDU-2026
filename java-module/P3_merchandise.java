import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

public class P3_merchandise {
    public static void main(String[] args) {
        String filename = "items.csv"; 
        if (args.length > 0) filename = args[0];

        String content;
        try {
            content = new String(Files.readAllBytes(Paths.get(filename)));
        } catch (IOException e) {
            System.err.println("Error reading file: " + filename);
            e.printStackTrace();
            return;
        }

        // Split and trim items
        String[] items = content.split(",");
        Map<String, Integer> counts = new HashMap<>();
        for (String item : items) {
            String t = item.trim();
            if (t.isEmpty()) continue;
            counts.put(t, counts.getOrDefault(t, 0) + 1);
        }

        // Sort by count desc, then name asc
        List<Map.Entry<String,Integer>> sorted = counts.entrySet()
            .stream()
            .sorted((a,b) -> {
                int c = Integer.compare(b.getValue(), a.getValue());
                if (c != 0) return c;
                return a.getKey().compareTo(b.getKey());
            })
            .collect(Collectors.toList());

        System.out.println("Top 3 items:");
        for (int i = 0; i < Math.min(3, sorted.size()); i++) {
            Map.Entry<String,Integer> e = sorted.get(i);
            System.out.println((i+1) + ". " + e.getKey() + " -> " + e.getValue());
        }
    }
}
