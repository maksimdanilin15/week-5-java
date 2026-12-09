import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Task1_2 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Ошибка: не указан путь к файлу.");
            return;
        }
        Path path = Paths.get(args[0]);
        try {
            String text = Files.readString(path);
            double entropy = calculateShannonEntropy(text);            System.out.printf("Энтропия: %.2f\n", entropy);
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    public static double calculateShannonEntropy(String str) {
        if (str == null || str.isEmpty()) return 0.0;
        Map<Character, Integer> frequencies = new HashMap<>();
        for (char c : str.toCharArray()) {
            frequencies.put(c, frequencies.getOrDefault(c, 0) + 1);
        }
        double entropy = 0.0;
        int length = str.length();
        for (int count : frequencies.values()) {
            double probability = (double) count / length;
            entropy -= probability * (Math.log(probability) / Math.log(2));
        }
        return entropy;
    }
}
