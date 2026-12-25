public class Menu {

    public void displayMenuOption(int opt) throws InvalidOptionException {
        // Validate that the option is between 1 and 3 inclusive
        if (opt < 1 || opt > 3) {
            throw new InvalidOptionException("Error: Option " + opt + " is invalid. Please select an option between 1 and 3.");
        }

        System.out.println("Menu option " + opt + " selected");
    }
}
