import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Driver {

    public static void main(String[] args) {

        List<Student> students = new ArrayList<Student>();

        students.add(new Student(1, "JJ. Jognson", 38));
        students.add(new Student(2, "P. Tibbs", 48));
        students.add(new Student(3, "W. Major", 28));
        students.add(new Student(4, "P. Turner", 60));
        students.add(new Student(5, "A. Ball", 20));
        students.add(new Student(6, "B. Smithy", 90));
        students.add(new Student(7, "R. Jules", 71));
        students.add(new Student(8, "T. Verne", 97));

        // ==========================================
        // LAB PART 1: A Student Stream
        // ==========================================

        // 1. Print all students
        System.out.println("--- 1.1 All Students ---");
        students.stream().forEach(System.out::println);

        // 2. Filter students with grade > 70%
        System.out.println("\n--- 1.2 Students with Grade > 70 ---");
        students.stream()
                .filter(s -> s.getGrade() > 70)
                .forEach(System.out::println);

        // 3. Map to uppercase names, sort alphabetically, collect to array
        System.out.println("\n--- 1.3 Sorted Uppercase Names ---");
        Object[] studentArray = students.stream()
                .map(s -> s.getName().toUpperCase())
                .sorted()
                .toArray();
        System.out.println(Arrays.toString(studentArray));

        // 4. Calculate average grade using mapToDouble()
        System.out.println("\n--- 1.4 Average Grade ---");
        double aveGrade = students.stream()
                .mapToDouble(Student::getGrade)
                .average()
                .getAsDouble();
        System.out.println("Average Grade: " + aveGrade);

        // ==========================================
        // LAB PART 2: Generated Streams
        // ==========================================

        // 1. IntStream from 90 to 100, cubed
        System.out.println("\n--- 2.1 Cubed Integers (90 to 100) ---");
        IntStream.range(90, 101)
                .map(n -> n * n * n)
                .forEach(System.out::println);

        // 2 & 3. Generate 10 random numbers (1-5), remove duplicates, collect to List
        System.out.println("\n--- 2.2 & 2.3 Unique Random Numbers ---");
        List<Integer> numList = Stream.generate(Math::random)
                .map(n -> (int) (n * 5 + 1))
                .limit(10)
                .distinct()
                .collect(Collectors.toList());

        for (int next : numList) {
            System.out.println("Next value is : " + next);
        }

        // ==========================================
        // EXTRA FEATURES: Advanced Stream Operations
        // ==========================================

        // 1. Group students by letter grade
        System.out.println("\n--- Extra 1: Grouped by Letter Grade ---");
        Map<String, List<Student>> groupedByGrade = students.stream()
                .collect(Collectors.groupingBy(student -> {
                    float grade = student.getGrade();
                    if (grade >= 90) return "A";
                    else if (grade >= 70) return "B";
                    else if (grade >= 50) return "C";
                    else return "Fail";
                }));

        groupedByGrade.forEach((letterGrade, studentList) -> {
            System.out.println("Grade " + letterGrade + ":");
            studentList.forEach(s -> System.out.println("   " + s));
        });

        // 2. Find highest and lowest scoring students
        System.out.println("\n--- Extra 2: Top & Bottom Performers ---");
        Optional<Student> topStudent = students.stream()
                .max(Comparator.comparingDouble(Student::getGrade));
        Optional<Student> lowestStudent = students.stream()
                .min(Comparator.comparingDouble(Student::getGrade));

        topStudent.ifPresent(s -> System.out.println("Highest Score: " + s));
        lowestStudent.ifPresent(s -> System.out.println("Lowest Score:  " + s));

        // 3. Partition into Pass (>= 50) and Fail (< 50)
        System.out.println("\n--- Extra 3: Pass / Fail Split ---");
        Map<Boolean, List<Student>> passFailMap = students.stream()
                .collect(Collectors.partitioningBy(s -> s.getGrade() >= 50));

        System.out.println("Passed (" + passFailMap.get(true).size() + "):");
        passFailMap.get(true).forEach(s -> System.out.println("   " + s));

        System.out.println("Failed (" + passFailMap.get(false).size() + "):");
        passFailMap.get(false).forEach(s -> System.out.println("   " + s));

        // 4. Full summary statistics
        System.out.println("\n--- Extra 4: Full Class Statistics ---");
        DoubleSummaryStatistics stats = students.stream()
                .mapToDouble(Student::getGrade)
                .summaryStatistics();

        System.out.println("Total Students: " + stats.getCount());
        System.out.println("Highest Grade:  " + stats.getMax());
        System.out.println("Lowest Grade:   " + stats.getMin());
        System.out.println("Average Grade:  " + stats.getAverage());
        System.out.println("Sum of Grades:  " + stats.getSum());
    }
}

