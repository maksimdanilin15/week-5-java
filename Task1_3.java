import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class Task1_3 {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Ошибка: укажите входной и выходной файлы.");
            return;
        }
        Path inputPath = Paths.get(args[0]);
        Path outputPath = Paths.get(args[1]);

        try {
            long fileSize = Files.size(inputPath);
            long maxMemory = Runtime.getRuntime().maxMemory();
            
            // Проверка на размер (если файл больше доступной памяти)
            if (fileSize > maxMemory) {
                System.out.println("Предупреждение: Файл слишком большой. Возможны проблемы с памятью.");
            }

            String text = Files.readString(inputPath);
            double entropy = calculateShannonEntropy(text);
            
            String result = String.format("Энтропия: %.2f\n", entropy);
            Files.writeString(outputPath, result);
            
            System.out.print(result);
            System.out.println("Результат записан в " + outputPath);

        } catch (IOException e) {
            System.out.println("Ошибка ввода-вывода: " + e.getMessage());
        }
    }
    // Метод calculateShannonEntropy аналогичен предыдущему заданию
}
