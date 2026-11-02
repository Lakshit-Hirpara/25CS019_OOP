import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class WordFrequency {
    public static void main(String[] args) {
        String paragraph = "The quick brown fox jumps over the lazy dog. The fox sees the dog.";
        Map<String, Integer> frequencies = new HashMap<>();
        for (String word : paragraph.toLowerCase().split("[^\\p{L}\\p{N}]+")) {
            if (!word.isBlank()) {
                frequencies.merge(word, 1, Integer::sum);
            }
        }
        List<Map.Entry<String, Integer>> words = new ArrayList<>(frequencies.entrySet());
        words.sort(Comparator.<Map.Entry<String, Integer>>comparingInt(Map.Entry::getValue)
                .reversed().thenComparing(Map.Entry::getKey));
        for (Map.Entry<String, Integer> entry : words) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}