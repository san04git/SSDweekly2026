public class Driver {

   
    public static void main(String[] args) {
        Census census = new Census();

        // Create several Person instances (height in cm, age in years, gender: true=Male, false=Female)
        Person p1 = new Person(175, 32, true);
        Person p2 = new Person(162, 24, false);
        Person p3 = new Person(185, 45, true);
        Person p4 = new Person(168, 19, false);
        Person p5 = new Person(170, 29, true);

        // Add people to the census
        census.addPerson(p1);
        census.addPerson(p2);
        census.addPerson(p3);
        census.addPerson(p4);
        census.addPerson(p5);

        System.out.println("=== Initial Census ===");
        System.out.println(census);

        // Test counting methods
        System.out.println("Total People: " + census.countPeople());
        System.out.println("Total Males: " + census.countMales());
        System.out.println("Total Females: " + census.countFemales());

        // Test removing a person
        System.out.println("\nRemoving: " + p5);
        boolean removed = census.removePerson(p5);
        System.out.println("Removal successful? " + removed);
        System.out.println("Updated Total People: " + census.countPeople());

        // Test sorting by Age
        census.sortOnAge();
        System.out.println("\n=== Sorted by Age (Ascending) ===");
        System.out.println(census);

        // Test sorting by Height
        census.sortOnHeight();
        System.out.println("=== Sorted by Height (Ascending) ===");
        System.out.println(census);

        // Test sorting by Gender
        census.sortOnGender();
        System.out.println("=== Sorted by Gender ===");
        System.out.println(census);
    }
}
