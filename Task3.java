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

public class Task3_c_ThreeExceptions {

    static class InvalidArgumentsException extends Exception {
        public InvalidArgumentsException(String message) {
            super(message);
        }
    }

    static class EmptyFileException extends Exception {
        public EmptyFileException(String message) {
            super(message);
        }
    }

    static class ResultWriteException extends Exception {
        public ResultWriteException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                throw new InvalidArgumentsException(
                        "Использование: java Task3_c_ThreeExceptions <входной_файл> <файл_результата>");
            }

            Path input = Paths.get(args[0]);
            Path output = Paths.get(args[1]);

            double entropy = calculateEntropy(input);
            writeResult(output, entropy);

            System.out.printf("Энтропия по Шеннону: %.6f бит/байт%n", entropy);
            System.out.println("Результат записан в: " + output.toAbsolutePath());

        } catch (InvalidArgumentsException e) {
            System.out.println("Ошибка аргументов: " + e.getMessage());
        } catch (EmptyFileException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (ResultWriteException e) {
            System.out.println("Ошибка записи результата: " + e.getMessage());
        } catch (NoSuchFileException e) {
            System.out.println("Ошибка: файл не найден: " + e.getFile());
        } catch (AccessDeniedException e) {
            System.out.println("Ошибка: нет доступа к файлу: " + e.getFile());
        } catch (InvalidPathException e) {
            System.out.println("Ошибка: некорректный путь к файлу");
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }

    public static double calculateEntropy(Path path) throws IOException, EmptyFileException {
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
            throw new EmptyFileException("входной файл пустой");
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

    private static void writeResult(Path output, double entropy) throws ResultWriteException {
        try {
            String text = String.format("Энтропия по Шеннону: %.6f бит/байт%n", entropy);
            Files.writeString(output, text, StandardCharsets.UTF_8);
        } catch (IOException | SecurityException e) {
            throw new ResultWriteException("не удалось записать файл результатов: " + e.getMessage(), e);
        }
    }
}
