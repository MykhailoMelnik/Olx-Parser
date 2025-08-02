package org.example;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class OLXsplit {

    public static void main(String[] args) {
        // Шлях до файлу з оголошеннями
        String inputFilePath = "/Users/mihajlomelnik/Downloads/olx/olx.txt";

        // Шлях до папки, де зберігатимуться файли
        String outputFolder = "/Users/mihajlomelnik/Downloads/olx/olx_parts";

        try {
            // Читання вмісту файлу
            String content = new String(Files.readAllBytes(Paths.get(inputFilePath)));

            // Видалення всіх посилань (URL) з тексту
            content = removeUrls(content);

            // Створення папки для збереження частин, якщо вона не існує
            File folder = new File(outputFolder);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Розбиття на частини по 3800 символів після "грн."
            List<String> parts = splitContentAfterPrice(content, 7000);

            // Запис кожної частини в окремий файл
            for (int i = 0; i < parts.size(); i++) {
                String partFilePath = outputFolder + File.separator + "part" + (i + 1) + ".txt";
                Files.write(Paths.get(partFilePath), parts.get(i).getBytes());
                System.out.println("Частина " + (i + 1) + " записана в " + partFilePath);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Метод для видалення посилань з тексту
    private static String removeUrls(String content) {
        // Регулярний вираз для знаходження посилань
        String urlPattern = "https?://\\S+";
        Pattern pattern = Pattern.compile(urlPattern);
        Matcher matcher = pattern.matcher(content);

        // Видалення всіх знайдених посилань
        return matcher.replaceAll("");
    }

    // Метод для розбиття тексту на частини після "грн." з максимальною кількістю символів
    private static List<String> splitContentAfterPrice(String content, int maxLength) {
        List<String> parts = new ArrayList<>();

        // Регулярний вираз для пошуку всіх місць, де зустрічається "грн."
        String pricePattern = "грн\\.";
        Pattern pattern = Pattern.compile(pricePattern);
        Matcher matcher = pattern.matcher(content);

        // Зберігаємо позиції, де є "грн."
        List<Integer> positions = new ArrayList<>();
        while (matcher.find()) {
            positions.add(matcher.end());
        }

        // Якщо знайдено "грн.", то розбиваємо на частини після цих місць
        int start = 0;
        StringBuilder currentPart = new StringBuilder();
        for (int i = 0; i < positions.size(); i++) {
            // Відрізаємо частину тексту між цією позицією та наступною
            int end = positions.get(i);
            String part = content.substring(start, end);

            // Якщо поточна частина перевищує maxLength, додаємо її в список частин і починаємо нову
            if (currentPart.length() + part.length() > maxLength) {
                parts.add(currentPart.toString());
                currentPart.setLength(0); // Очищаємо StringBuilder
            }

            currentPart.append(part); // Додаємо частину в поточний блок
            start = end; // Оновлюємо стартову позицію для наступного "грн."
        }

        // Якщо залишився текст після останнього "грн."
        if (start < content.length()) {
            String remainingPart = content.substring(start);
            if (currentPart.length() + remainingPart.length() > maxLength) {
                // Якщо поточний блок перевищує maxLength, додаємо його в список
                parts.add(currentPart.toString());
                currentPart.setLength(0);
            }
            currentPart.append(remainingPart);
        }

        // Додаємо останню частину, якщо є
        if (currentPart.length() > 0) {
            parts.add(currentPart.toString());
        }

        return parts;
    }
}