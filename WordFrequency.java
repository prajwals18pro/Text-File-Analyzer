import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WordFrequency {

// Count the total number of words
public static int countWords(String text) {

    Matcher matcher = Pattern.compile("[\\p{L}\\p{N}]+(?:'[\\p{L}\\p{N}]+)?")
            .matcher(text);

    int count = 0;

    while (matcher.find()) {
        count++;
    }

    return count;
}

// Calculate the frequency of each word using HashMap
public static Map<String, Integer> calculateFrequency(String text) {

    Map<String, Integer> frequencyMap = new HashMap<>();

    Matcher matcher = Pattern.compile("[\\p{L}\\p{N}]+(?:'[\\p{L}\\p{N}]+)?")
            .matcher(text.toLowerCase());

    while (matcher.find()) {

        String word = matcher.group();

        frequencyMap.put(
            word,
            frequencyMap.getOrDefault(word, 0) + 1
        );
    }

    return frequencyMap;
}

}
