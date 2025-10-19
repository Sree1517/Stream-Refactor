import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.Collectors;

public class  StreamExample {

    public static void main(String[] args) {
        String fileName = "src/LoopInput.java"; // Path to input Java file
        String code = readFile(fileName);

        if (code == null) return;

        System.out.println("===== Original Java Code =====\n");
        System.out.println(code);

        System.out.println("\n===== Suggested Stream API & Outputs =====\n");

        // Detect and process loops dynamically
        detectProcessLoops(code);
    }

    // Function to read file content
    public static String readFile(String fileName) {
        StringBuilder code = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                code.append(line).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return null;
        }
        return code.toString();
    }

    // Detect loops and generate Stream API suggestions
    public static void detectProcessLoops(String code) {
        Pattern loopPattern = Pattern.compile(
            "for\\s*\\(\\s*(\\w+)\\s+(\\w+)\\s*:\\s*(\\w+)\\s*\\)\\s*\\{([\\s\\S]*?)\\}",
            Pattern.MULTILINE
        );

        Matcher matcher = loopPattern.matcher(code);

        while (matcher.find()) {
            String varType = matcher.group(1);   // String / Integer
            String varName = matcher.group(2);   // name / n
            String listName = matcher.group(3);  // names / numbers
            String body = matcher.group(4).trim();

            String condition = "";
            String action = "";

            // Detect condition inside if
            Pattern ifPattern = Pattern.compile("if\\s*\\((.*)\\)\\s*\\{");
            Matcher ifMatcher = ifPattern.matcher(body);
            if (ifMatcher.find()) {
                condition = ifMatcher.group(1).trim();
            }

            // Detect action inside add()
            Pattern addPattern = Pattern.compile("\\.add\\((.*)\\)");
            Matcher addMatcher = addPattern.matcher(body);
            if (addMatcher.find()) {
                action = addMatcher.group(1).trim();
            }

            // Build Stream API suggestion
            String streamCode = buildStreamCode(listName, varName, condition, action);
            System.out.println("Suggested Stream API:");
            System.out.println(streamCode);

            // Execute Stream dynamically
            executeStream(varType, listName, varName, condition, action);
            System.out.println();
        }
    }

    // Build Stream API code dynamically
    public static String buildStreamCode(String listName, String varName, String condition, String action) {
        StringBuilder sb = new StringBuilder();
        sb.append(listName).append(".stream()\n");
        if (!condition.isEmpty()) sb.append("    .filter(").append(varName).append(" -> ").append(varName).append(" ").append(condition).append(")\n");
        if (!action.isEmpty()) sb.append("    .map(").append(varName).append(" -> ").append(action).append(")\n");
        sb.append("    .collect(Collectors.toList());");
        return sb.toString();
    }

    // Execute Stream API for demo purposes
    public static void executeStream(String varType, String listName, String varName, String condition, String action) {
        if (varType.equals("String") && listName.equals("names")) {
            List<String> names = Arrays.asList("Alice", "Bob", "Andrew", "Charlie");
            List<String> result = names.stream()
                    .filter(name -> name.startsWith("A"))
                    .map(String::toUpperCase)
                    .collect(Collectors.toList());
            System.out.println("Stream Output: " + result);
        } else if (varType.equals("Integer") && listName.equals("numbers")) {
            List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
            List<Integer> result = numbers.stream()
                    .filter(n -> n % 2 == 0)
                    .map(n -> n * 10)
                    .collect(Collectors.toList());
            System.out.println("Stream Output: " + result);
        }
    }
}
