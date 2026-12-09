import java.util.Map;

public class TextAnalyzerTest {

public static void main(String[] args) {

    System.out.println("TEXT FILE ANALYZER - TESTING");
    System.out.println("================================");

    // Test 1: Word counting
    String text1 = "Hello World Java";

    int words = WordFrequency.countWords(text1);

    System.out.println("\nTest 1: Word Counting");
    System.out.println("Expected: 3");
    System.out.println("Actual: " + words);
    System.out.println(words == 3 ? "PASSED" : "FAILED");

    // Test 2: Word frequency
    String text2 = "Java Java Python";

    Map<String, Integer> frequency =
            WordFrequency.calculateFrequency(text2);

    System.out.println("\nTest 2: Word Frequency");
    System.out.println("Expected Java: 2");
    System.out.println("Actual Java: " + frequency.get("java"));
    System.out.println(
            frequency.get("java") == 2 ? "PASSED" : "FAILED"
    );

    // Test 3: Empty text
    String text3 = "";

    int emptyWords = WordFrequency.countWords(text3);

    System.out.println("\nTest 3: Empty Text");
    System.out.println("Expected: 0");
    System.out.println("Actual: " + emptyWords);
    System.out.println(
            emptyWords == 0 ? "PASSED" : "FAILED"
    );

    // Test 4: Repeated words
    String text4 = "Java Java Java";

    Map<String, Integer> repeated =
            WordFrequency.calculateFrequency(text4);

    System.out.println("\nTest 4: Repeated Words");
    System.out.println("Expected Java: 3");
    System.out.println("Actual Java: " + repeated.get("java"));
    System.out.println(
            repeated.get("java") == 3 ? "PASSED" : "FAILED"
    );

    System.out.println("\n================================");
    System.out.println("TESTING COMPLETED");
}

}
