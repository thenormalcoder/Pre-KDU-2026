import java.util.*;

public class P2_ticket {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 10 ticket categories (press Enter after each):");

        List<String> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            String s = sc.nextLine().trim();
            if (s.isEmpty()) {
                System.out.println("Empty input detected — please enter a category.");
                i--;
                continue;
            }
            list.add(s);
        }
        sc.close();

        Set<String> set = new HashSet<>(list);

        
        Map<String, Integer> counts = new LinkedHashMap<>(); 
        for (String s : list) counts.put(s, counts.getOrDefault(s, 0) + 1);

        System.out.println("\nArrayList: " + list);
        System.out.println("\nHashSet: " + set);
        System.out.println("\nHashMap: " + counts);
    }
}
