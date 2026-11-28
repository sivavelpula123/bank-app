package JPMC.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListEnhancements {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(Arrays.asList("Ravi", "Anita", "Siva", "John"));

        names.replaceAll(String::toUpperCase);
        names.removeIf(name -> name.startsWith("A"));
        names.sort(String::compareTo);
        names.forEach(System.out::println);
    }
}
