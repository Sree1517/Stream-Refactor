import java.util.*;

public class LoopInput {
    public static void main(String[] args) {
        List<String> fruits = Arrays.asList("Apple", "Banana", "Avocado", "Cherry", "Apricot");
        List<String> resultFruits = new ArrayList<>();
        for (String fruit : fruits) {
            if (fruit.startsWith("A")) {
                resultFruits.add(fruit.toLowerCase());
            }
        }

        List<Integer> scores = Arrays.asList(10, 15, 20, 25, 30, 35);
        List<Integer> resultScores = new ArrayList<>();
        for (Integer score : scores) {
            if (score > 20) {
                resultScores.add(score / 5);
            }
        }
    }
}
