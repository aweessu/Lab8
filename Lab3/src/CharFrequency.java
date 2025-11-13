import java.util.*;
import java.util.stream.*;

public class CharFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Введите строку:");
        String input = sc.nextLine().toLowerCase();

        Map<Character, Integer> freq = new HashMap<>();

        for (char c : input.toCharArray()) {
            if (c == ' ') continue;
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        List<Map.Entry<Character, Integer>> sorted =
                freq.entrySet().stream()
                        .sorted((e1, e2) -> {
                            int cmp = Integer.compare(e2.getValue(), e1.getValue());
                            if (cmp != 0) return cmp;
                            return Character.compare(e1.getKey(), e2.getKey());
                        })
                        .collect(Collectors.toList());

        for (Map.Entry<Character, Integer> e : sorted) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}
