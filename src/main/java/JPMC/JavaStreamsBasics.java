package JPMC;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JavaStreamsBasics {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Siva", "Anita", "Ravi", "Anita", "John");

        List<String> upperCaseNames = names.stream()
                .filter(name -> name.startsWith("A"))
                .distinct()
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());

        int totalNameLength = names.stream()
                .mapToInt(String::length)
                .sum();

        System.out.println("Filtered and sorted names: " + upperCaseNames);
        System.out.println("Total name length: " + totalNameLength);
    }
}
