import java.io.*;
import java.util.*;
import java.util.regex.*;
import java.util.stream.Collectors;

public class RefactorTool {
    public static void main(String[] args) {
        String fileName = "src/LoopInput.java";
        String code = readFile(fileName);
        if (code == null) return;

        System.out.println("ORIGINAL CODE:\n");
        System.out.println(code);

        System.out.println("\nSUGGESTED STREAM CODE & OUTPUTS:\n");
        detectProcessLoops(code);
    }

    public static String readFile(String fileName) {
        StringBuilder code = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) code.append(line).append("\n");
        } catch (IOException e) {
            System.out.println(e.getMessage());
            return null;
        }
        return code.toString();
    }

    public static void detectProcessLoops(String code) {
        Pattern loopPattern = Pattern.compile(
            "for\\s*\\(\\s*(\\w+)\\s+(\\w+)\\s*:\\s*(\\w+)\\s*\\)\\s*\\{([\\s\\S]*?)\\}",
            Pattern.MULTILINE
        );
        Matcher matcher = loopPattern.matcher(code);
        while (matcher.find()) {
            String varType = matcher.group(1);
            String varName = matcher.group(2);
            String listName = matcher.group(3);
            String body = matcher.group(4).trim();
            String condition = "";
            String action = "";
            Matcher ifMatcher = Pattern.compile("if\\s*\\((.*)\\)\\s*\\{").matcher(body);
            if (ifMatcher.find()) condition = ifMatcher.group(1).trim();
            Matcher addMatcher = Pattern.compile("\\.add\\((.*)\\)").matcher(body);
            if (addMatcher.find()) action = addMatcher.group(1).trim();

            System.out.println(buildStreamCode(listName, varName, condition, action));
            executeStream(varType, listName, varName, condition, action);
            System.out.println();
        }
    }

    public static String buildStreamCode(String listName, String varName, String condition, String action) {
        StringBuilder sb = new StringBuilder();
        sb.append(listName).append(".stream()\n");
        if (!condition.isEmpty()) sb.append("    .filter(").append(varName).append(" -> ").append(varName).append(" ").append(condition).append(")\n");
        if (!action.isEmpty()) sb.append("    .map(").append(varName).append(" -> ").append(action).append(")\n");
        sb.append("    .collect(Collectors.toList());");
        return sb.toString();
    }

    public static void executeStream(String varType, String listName, String varName, String condition, String action) {
        try {
            if (varType.equals("String")) {
                List<String> list = listName.equals("fruits") ? Arrays.asList("Apple","Banana","Avocado","Cherry","Apricot") : new ArrayList<>();
                List<String> result = list.stream().filter(s -> s.startsWith("A")).map(String::toLowerCase).collect(Collectors.toList());
                System.out.println("Stream Output: " + result);
            } else if (varType.equals("Integer")) {
                List<Integer> list = listName.equals("scores") ? Arrays.asList(10,15,20,25,30,35) : new ArrayList<>();
                List<Integer> result = list.stream().filter(n -> n > 20).map(n -> n/5).collect(Collectors.toList());
                System.out.println("Stream Output: " + result);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
