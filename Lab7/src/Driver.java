public class Driver {

    public static void main(String[] args) {
        
        // --- PROJECT 1 TESTS ---
        System.out.println("=== Project 1: NameManager ===");
        NameManager manager = new NameManager();

        manager.addName("M.Mickleson");
        manager.addName("Johnua Taylor Biggs");
        manager.addName("P.Smith");
        manager.addName("Peter Jonathan Smythton");
        manager.addName("P.Thompson");

        System.out.println("All names:");
        manager.printNames();

        manager.removeLongNames();

        System.out.println("\nNames after removing long ones:");
        manager.printNames();

        // --- PROJECT 2 TESTS ---
        System.out.println("\n=== Project 2: NumberSorter ===");
        NumberSorter sorter = new NumberSorter();

        System.out.println("Ascending:");
        sorter.sort(new int[] {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, true);
        sorter.sort(new int[] {1, 2, 3, 4}, true);
        sorter.sort(new int[] {4, 3, 2, 1}, true);

        System.out.println("\nDescending:");
        sorter.sort(new int[] {1, 9, 2, 3, 10, 8, 12, 1, 99, 2, 43, 68, 109, 0}, false);
    }
}

