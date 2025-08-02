package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

public class OLXParser {

    public static void main(String[] args) {
        var id =1;


        try {
            String baseUrl = "https://www.olx.ua/uk/elektronika/kompyutery-i-komplektuyuschie/nastolnye-kompyutery/q-компьютер/?currency=UAH&search%5Bfilter_float_price:from%5D=9000&search%5Bfilter_float_price:to%5D=10000"; // Заміни на потрібну категорію
            String currentPageUrl = baseUrl;

            while (currentPageUrl != null) {
                // Завантажуємо сторінку
                Document doc = Jsoup.connect(currentPageUrl)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                        .referrer("https://www.google.com")
                        .get();

                // Отримуємо всі оголошення
                Elements ads = doc.select("div[data-cy=l-card]");
                for (Element ad : ads) {

                    // Отримуємо заголовок
                    Element titleElement = ad.selectFirst("div[data-cy=ad-card-title] h4");
                    String title = titleElement != null ? titleElement.text() : "Немає назви";

                    // Отримуємо ціну
                    Element priceElement = ad.selectFirst("p[data-testid=ad-price]");
                    String price = priceElement != null ? priceElement.text() : "Ціна не вказана";

                    // Отримуємо посилання на оголошення
                    Element linkElement = ad.selectFirst("a.css-qo0cxu");
                    String link = linkElement != null ? linkElement.attr("href") : "Немає посилання";

                    // Якщо лінк відносний, додаємо домен OLX
                    if (!link.startsWith("http")) {
                        link = "https://www.olx.ua" + link;
                    }

//                    System.out.println(id);
                    System.out.println("Назва: " + title);
                    System.out.println("Ціна: " + price);
                    System.out.println();
//                    System.out.println("Посилання: " + link);

//                    System.out.println("----------------------");
                    id++;
                }

                // Шукаємо посилання на наступну сторінку
                Element nextPageElement = doc.selectFirst("a[data-testid=pagination-forward]");
                if (nextPageElement != null) {
                    String nextPageUrl = nextPageElement.attr("href");
//                    System.out.println("Знайдено наступну сторінку: " + nextPageUrl);

                    if (!nextPageUrl.startsWith("http")) { // Якщо лінк відносний, додаємо базовий URL
                        nextPageUrl = "https://www.olx.ua" + nextPageUrl;
                    }

                    currentPageUrl = nextPageUrl;
                } else {
                    System.out.println("Наступна сторінка не знайдена.");
                    currentPageUrl = null;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}