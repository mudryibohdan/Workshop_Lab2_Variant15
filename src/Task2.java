import java.util.ArrayList;
import java.util.List;

public class Task2 {
    public static void main(String[] args) {
        String text = "The quick brown fox jumps over the lazy dog. " +
                "A wonderful serenity has taken possession of my entire soul. " +
                "Beautiful nature surrounds us everywhere we go.";

        System.out.println("Текст:");
        System.out.println(text);
        System.out.println();

        String[] words = text.split("[\\s,.!?;:]+");

        int maxLength = 0;
        for (String word : words) {
            if (word.length() > maxLength) {
                maxLength = word.length();
            }
        }

        List<String> maxWords = new ArrayList<>();
        for (String word : words) {
            if (word.length() == maxLength) {
                boolean alreadyAdded = false;
                for (String w : maxWords) {
                    if (w.equals(word)) {
                        alreadyAdded = true;
                        break;
                    }
                }
                if (!alreadyAdded) {
                    maxWords.add(word);
                }
            }
        }

        System.out.println("Максимальна довжина слова: " + maxLength);
        System.out.println("Слова максимальної довжини:");
        for (String word : maxWords) {
            System.out.println("  " + word);
        }
    }
}