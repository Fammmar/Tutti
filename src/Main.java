import java.io.*;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class Main {
    public static void main(String[] args) {
        // Пример использования
        String fileURL = "https://rus.hitmotop.com/song/79363359"+".mp3";

        String saveDir = "C:\\Users\\Anna\\Desktop";

        try {
            // Создаем директорию для загрузок
            createDirectoryIfNotExists(saveDir);

            // Загружаем файл с использованием NIO
            downloadFileNIO(fileURL, saveDir);

            // Или используем IO метод
            // downloadFileIO(fileURL, saveDir);

        } catch (IOException e) {
            System.err.println("Ошибка : " + e.getMessage());
            e.printStackTrace();
        }
    }
    public static void downloadFileNIO(String fileURL,String saveDir) throws IOException {
        // Создаем объект URL из строки
        URL url = new URL(fileURL);

        // Извлекаем имя файла из URL
        String fileName = getFileNameFromURL(url);

        String  result = fileName.substring(0,fileName.length()-4);

        // Создаем полный путь для сохранения файла
        String filePath = saveDir + File.separator + fileName;

        System.out.println("Загрузка файла: " + fileName);

        System.out.println("Сохраняем в: " + filePath);
        // Загружаем файл с использованием Files.copy
        try (InputStream in = url.openStream()) {
            Files.copy(in, Paths.get(filePath), StandardCopyOption.REPLACE_EXISTING);

        }
        System.out.println("Файл загружен");
        System.out.println("Открываем файл...");
        try{
            String player ="C:\\Program Files (x64)\\Windows Media\\Tutti.exe";
            String song ="C:\\Users\\Anna\\Desktop \\"+result;

            ProcessBuilder pb = new ProcessBuilder(player,song);
            pb.start();
        }catch (IOException e){

        }
          }
    public static void downloadFileIO(String fileURL,String photo, String saveDir) throws IOException {
        URL url = new URL(fileURL);
        String fileName = getFileNameFromURL(url);
        String filePath = saveDir + File.separator + fileName;

        System.out.println("Загрузка файла (IO метод): " + fileName);

        // Открываем соединение с URL
        try (InputStream in = url.openStream();
             FileOutputStream out = new FileOutputStream(filePath)) {
            byte[] buffer = new byte[4096];
            int bytesRead;
            // Читаем данные порциями и записываем в файл
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
        System.out.println("Файл загружен!");
    }
    private static String getFileNameFromURL(URL url) {
        String path = url.getPath();
        return path.substring(path.lastIndexOf('/') + 1);
    }
    private static void createDirectoryIfNotExists(String dirPath) {
        File directory = new File(dirPath);
        if (!directory.exists()) {
            directory.mkdirs();
            System.out.println("Создана директория: " + dirPath);
        }}}