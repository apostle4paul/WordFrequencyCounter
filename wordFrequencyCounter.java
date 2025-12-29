import java.io.*;
import java.util.*;

public class wordFrequencyCounter {
    public static void main(String[] args) {
        String filePath = "book.txt"; 

        Map<String, Integer> freq = new HashMap<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(filePath));
            String line;
            while ((line = br.readLine()) != null) {
                line = line.toLowerCase();
                String[] words = line.split("\\W+");
                for (String w : words) {
                    if (w.isEmpty()) continue;
                    freq.put(w, freq.getOrDefault(w, 0) + 1);
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error reading the file: " + e.getMessage());
        }

    // Sorting based on their frequency
        List<Map.Entry<String, Integer>> sortedList = new ArrayList<>(freq.entrySet());
        sortedList.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Top 10 frequent words:");
        for (int i = 0; i < Math.min(10, sortedList.size()); i++) {
            Map.Entry<String, Integer> e = sortedList.get(i);
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
