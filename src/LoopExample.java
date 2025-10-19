import java.util.*;

public class LoopExample {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie");
        List<String> resultStrings = new ArrayList<>();

        for (String name : names) {
            if (name.startsWith("A")) {
                resultStrings.add(name.toUpperCase());
            }
        }

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> resultNumbers = new ArrayList<>();

        for (Integer n : numbers) {
            if (n % 2 == 0) {
                resultNumbers.add(n * 10);
            }
        }
    }
}
