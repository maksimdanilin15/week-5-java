package com.example.demo3;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Task1_c_EntropyToFile {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Использование: java Task1_c_EntropyToFile <входной_файл> <файл_результата>");
            return;
        }
        try {
            Path input = Paths.get(args[0]);
            Path output = Paths.get(args[1]);

            double entropy = calculateEntropy(input);
            String text = String.format("Энтропия по Шеннону: %.6f бит/байт%n", entropy);
            Files.writeString(output, text, StandardCharsets.UTF_8);

            System.out.printf("Энтропия по Шеннону: %.6f бит/байт%n", entropy);
            System.out.println("Результат записан в: " + output.toAbsolutePath());

        } catch (NoSuchFileException e) {
            System.out.println("Ошибка: файл не найден: " + e.getFile());
        } catch (AccessDeniedException e) {
            System.out.println("Ошибка: нет доступа к файлу: " + e.getFile());
        } catch (InvalidPathException e) {
            System.out.println("Ошибка: некорректный путь к файлу");
        } catch (IOException e) {
            System.out.println("Ошибка чтения/записи: " + e.getMessage());
        }
    }

    public static double calculateEntropy(Path path) throws IOException {
        double[] freq = new double[256];
        double total = 0.0;
        byte[] buffer = new byte[8192];

        try (InputStream in = Files.newInputStream(path)) {
            int read;
            while ((read = in.read(buffer)) != -1) {
                for (int i = 0; i < read; i++) {
                    freq[buffer[i] & 0xFF]++;
                }
                total += read;
            }
        }

        if (total == 0) {
            return 0.0;
        }

        double entropy = 0.0;
        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                double p = freq[i] / total;
                entropy -= p * (Math.log(p) / Math.log(2));
            }
        }
        return entropy;
    }
}
