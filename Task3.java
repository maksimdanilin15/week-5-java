import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// 1. Собственное исключение: файл не найден
class CustomFileNotFoundException extends IOException {
    public CustomFileNotFoundException(String message) { super(message); }
}
// 2. Собственное исключение: файл пуст
class EmptyFileException extends Exception {
    public EmptyFileException(String message) { super(message); }
}
// 3. Собственное исключение: слишком большой файл
class FileTooLargeException extends Exception {
    public FileTooLargeException(String message) { super(message); }
}

public class Task3 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Укажите файл.");
            return;
        }
        Path path = Paths.get(args[0]);

        try {
            processFile(path);
        } catch (CustomFileNotFoundException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (EmptyFileException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (FileTooLargeException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Общая ошибка IO: " + e.getMessage());
        }
    }

    public static void processFile(Path path) throws CustomFileNotFoundException, EmptyFileException, FileTooLargeException, IOException {
        if (!Files.exists(path)) {
            throw new CustomFileNotFoundException("Файл не найден: " + path);
        }
        long size = Files.size(path);
        if (size == 0) {
            throw new EmptyFileException("Файл пуст.");
        }
        if (size > 1_000_000_000L) { // 1 ГБ
            throw new FileTooLargeException("Файл слишком большой.");
        }
        
        System.out.println("Файл прочитан успешно. Размер: " + size + " байт.");
    }
}
