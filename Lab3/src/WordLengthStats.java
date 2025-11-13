import java.util.*;
import java.util.stream.*;

public class WordLengthStats {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите слова через пробел:");
        String line = sc.nextLine();

        List<String> words = Arrays.stream(line.split("\\s+"))
                .filter(w -> !w.isEmpty())
                .collect(Collectors.toList());

        if (words.isEmpty()) {
            System.out.println("Нет слов, пустота как в голове у одногруппников.");
            return;
        }

        String shortest = words.stream()
                .min(Comparator.comparingInt(String::length))
                .get();

        String longest = words.stream()
                .max(Comparator.comparingInt(String::length))
                .get();

        double avgLength = words.stream()
                .mapToInt(String::length)
                .average()
                .orElse(0);

        Map<Integer, Long> lengthCounts = words.stream()
                .collect(Collectors.groupingBy(
                        String::length,
                        Collectors.counting()
                ));

        System.out.println("Самое короткое слово: " + shortest);
        System.out.println("Самое длинное слово: " + longest);
        System.out.println("Средняя длина слова: " + avgLength);
        System.out.println("Кол-во слов по длине:");
        for (Map.Entry<Integer, Long> e : lengthCounts.entrySet()) {
            System.out.println("Длина " + e.getKey() + " -> " + e.getValue() + " слов(а)");
        }
    }
}
