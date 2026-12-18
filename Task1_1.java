package com.example.demo3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.MalformedInputException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AccessDeniedException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Task1_1 {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Использование: java Task1_1 <файл>");
            return;
        }
        try {
            Path path = Paths.get(args[0]);
            var decoder = StandardCharsets.UTF_8.newDecoder()
                    .onMalformedInput(CodingErrorAction.REPORT)
                    .onUnmappableCharacter(CodingErrorAction.REPORT);

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(Files.newInputStream(path), decoder))) {
                char[] buffer = new char[8192];
                int read;
                while ((read = reader.read(buffer)) != -1) {
                    System.out.print(new String(buffer, 0, read));
                }
            }
        } catch (NoSuchFileException e) {
            System.out.println("Ошибка: файл не найден: " + e.getFile());
        } catch (AccessDeniedException e) {
            System.out.println("Ошибка: нет доступа к файлу: " + e.getFile());
        } catch (MalformedInputException e) {
            System.out.println("Ошибка: файл не является текстом в кодировке UTF-8");
        } catch (InvalidPathException e) {
            System.out.println("Ошибка: некорректный путь к файлу");
        } catch (IOException e) {
            System.out.println("Ошибка чтения: " + e.getMessage());
        }
    }
}
	}
