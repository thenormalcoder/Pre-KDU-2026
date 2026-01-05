import java.util.*;

public class Part2_TicketCategories {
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

        // Counts
        Map<String, Integer> counts = new LinkedHashMap<>(); 
        for (String s : list) counts.put(s, counts.getOrDefault(s, 0) + 1);

        System.out.println("\nArrayList: " + list);
        System.out.println("\nHashSet: " + set);
        System.out.println("\nHashMap: " + counts);
    }
}


// import java.util.*;

// public class Part2_TicketCategoriesObjects {


//     static class Ticket {
//         String type;
//         int price;
//         String section;

//         Ticket(String type, int price, String section) {
//             this.type = type;
//             this.price = price;
//             this.section = section;
//         }

//         // Override equals() to define when two Ticket objects are "equal"
//         @Override
//         public boolean equals(Object o) {
//             if (this == o) return true;                       // same reference
//             if (!(o instanceof Ticket)) return false;         // not a Ticket
//             Ticket t = (Ticket) o;
//             return price == t.price &&
//                    Objects.equals(type, t.type) &&
//                    Objects.equals(section, t.section);
//         }

//         // Override hashCode() so HashSet knows how to group duplicates
//         @Override
//         public int hashCode() {
//             return Objects.hash(type, price, section);
//         }

//         @Override
//         public String toString() {
//             return String.format("{type: '%s', price: %d, section: '%s'}", type, price, section);
//         }
//     }

//     public static void main(String[] args) {

//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter 5 ticket entries in format: type,price,section");
//         System.out.println("Example: VIP,500,A");

//         List<Ticket> list = new ArrayList<>();
//         int count = 0;

//         while (count < 5) {   // you can make it 10 also
//             System.out.print((count + 1) + ": ");

//             String input = sc.nextLine().trim();
//             if (input.isEmpty()) {
//                 System.out.println("Input cannot be empty. Try again.");
//                 continue;
//             }

//             // Split input
//             String[] parts = input.split(",");
//             if (parts.length != 3) {
//                 System.out.println("Invalid input! Format must be type,price,section");
//                 continue;
//             }

//             String type = parts[0].trim();
//             String priceStr = parts[1].trim();
//             String section = parts[2].trim();

//             // Validation
//             if (type.isEmpty()) {
//                 System.out.println("Type cannot be empty. Try again.");
//                 continue;
//             }
//             if (section.isEmpty()) {
//                 System.out.println("Section cannot be empty. Try again.");
//                 continue;
//             }

//             int price;
//             try {
//                 price = Integer.parseInt(priceStr);
//                 if (price <= 0) {
//                     System.out.println("Price must be positive. Try again.");
//                     continue;
//                 }
//             } catch (NumberFormatException e) {
//                 System.out.println("Price must be a valid integer.");
//                 continue;
//             }

//             // Create ticket object
//             Ticket ticket = new Ticket(type, price, section);
//             list.add(ticket);
//             count++;
//         }

//         sc.close();

//         // HashSet to remove duplicates using equals() and hashCode()
//         Set<Ticket> uniqueTickets = new HashSet<>(list);

//         // Count by type
//         Map<String, Integer> typeCounts = new HashMap<>();
//         for (Ticket t : list) {
//             typeCounts.put(t.type, typeCounts.getOrDefault(t.type, 0) + 1);
//         }

//         // Output results
//         System.out.println("\nAll tickets (List):");
//         System.out.println(list);

//         System.out.println("\nUnique tickets (HashSet removes duplicates):");
//         System.out.println(uniqueTickets);

//         System.out.println("\nCounts by ticket type:");
//         System.out.println(typeCounts);

//         // Additional: Unique types only
//         Set<String> uniqueTypes = new HashSet<>();
//         for (Ticket t : list) uniqueTypes.add(t.type);

//         System.out.println("\nUnique types only:");
//         System.out.println(uniqueTypes);
//     }
// }

