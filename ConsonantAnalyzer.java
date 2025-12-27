package UnitFive;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class ConsonantAnalyzer {
    private static final Set<Character> CONSONANTS = Set.of(
            'б','в','г','д','ж','з','й','к','л','м','н','п','р','с','т','ф','х','ц','ч','ш','щ',
            'Б','В','Г','Д','Ж','З','Й','К','Л','М','Н','П','Р','С','Т','Ф','Х','Ц','Ч','Ш','Щ'
    );

    public static void analyze(String filename) throws IOException {
        String text = String.join(" ", Files.readAllLines(Paths.get(filename)));
        String[] words = text.split("\\s+");

        Map<Character, Set<String>> consonantToWords = new HashMap<>();

        for (String word : words) {
            Set<Character> uniqueConsonants = new HashSet<>();
            for (char c : word.toCharArray()) {
                char lower = Character.toLowerCase(c);
                if (CONSONANTS.contains(lower)) {
                    uniqueConsonants.add(lower);
                }
            }
            for (char cons : uniqueConsonants) {
                consonantToWords.computeIfAbsent(cons, k -> new HashSet<>()).add(word);
            }
        }

        List<Character> result = new ArrayList<>();
        for (Map.Entry<Character, Set<String>> entry : consonantToWords.entrySet()) {
            if (entry.getValue().size() == 1) {
                result.add(entry.getKey());
            }
        }

        result.sort(Character::compareTo);
        for (char c : result) {
            System.out.print(c + " ");
        }
        System.out.println();
    }
}