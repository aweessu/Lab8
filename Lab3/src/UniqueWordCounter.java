import java.util.*;

public class UniqueWordCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите текст:");
        String text = sc.nextLine();

        String[] words = text.split("\\W+");

        Set<String> uniqueWords = new TreeSet<>();

        for (String w : words) {
            if (!w.isEmpty()) {
                uniqueWords.add(w.toLowerCase());
            }
        }

        System.out.println("Количество уникальных слов: " + uniqueWords.size());
        System.out.println("Уникальные слова:");
        for (String w : uniqueWords) {
            System.out.println(w);
        }
    }
}
