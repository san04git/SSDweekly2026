public class Driver {

    public static void main(String[] args) {
        // --- Part 1: Testing ArrayProcessor ---
        ArrayProcessor ap = new ArrayProcessor();
        int len = ap.getArrayLength(new String[] {"one", "two", "three"});
        System.out.println("Array length is " + len);

        System.out.println("----------------------------------------");

        // --- Part 2: Testing Menu and InvalidOptionException ---
        Menu menu = new Menu();
        int[] testOptions = {1, 2, 3, 0, 5, -1};

        // Iterate through valid and invalid options to verify exception handling
        for (int opt : testOptions) {
            try {
                menu.displayMenuOption(opt);
            } catch (InvalidOptionException e) {
                // Catch and display the custom error message from the exception
                System.out.println(e.getMessage());
            }
        }
    }
}

