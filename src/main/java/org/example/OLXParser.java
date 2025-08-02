package org.example;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;

public class OLXParser {

    public List<OLXAd> parseAds(String baseUrl, boolean showTitle, boolean showPrice, boolean showLink, boolean showLocation, boolean showDate) {
        List<OLXAd> ads = new ArrayList<>();
        var id = 1;

        try {
            String currentPageUrl = baseUrl;

            while (currentPageUrl != null) {
                // Завантажуємо сторінку
                Document doc = Jsoup.connect(currentPageUrl)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                        .referrer("https://www.google.com")
                        .get();

                // Отримуємо всі оголошення
                Elements adElements = doc.select("div[data-cy=l-card]");
                for (Element ad : adElements) {

                    // Отримуємо заголовок
                    Element titleElement = ad.selectFirst("div[data-cy=ad-card-title] h4");
                    String title = titleElement != null ? titleElement.text() : "Немає назви";

                    // Отримуємо ціну
                    Element priceElement = ad.selectFirst("p[data-testid=ad-price]");
                    String price = priceElement != null ? priceElement.text() : "Ціна не вказана";

                    // Отримуємо посилання на оголошення - спробуємо різні селектори
                    String link = "Немає посилання";
                    Element linkElement = ad.selectFirst("a.css-qo0cxu");
                    
                    if (linkElement == null) {
                        linkElement = ad.selectFirst("a[href*='/uk/d/']");
                    }
                    if (linkElement == null) {
                        linkElement = ad.selectFirst("a[data-cy='l-card']");
                    }
                    if (linkElement == null) {
                        linkElement = ad.selectFirst("a");
                    }
                    
                    if (linkElement != null) {
                        link = linkElement.attr("href");
                    }

                    // Якщо лінк відносний, додаємо домен OLX
                    if (link != null && !link.equals("Немає посилання") && !link.startsWith("http")) {
                        link = "https://www.olx.ua" + link;
                    }

                    // Отримуємо місце та дату
                    String location = "Місце не вказано";
                    String date = "Дата не вказана";
                    
                    Element locationElement = ad.selectFirst("p:contains('-')");
                    if (locationElement != null) {
                        String locationText = locationElement.text();
                        if (locationText.contains(" - ")) {
                            String[] parts = locationText.split(" - ");
                            if (parts.length >= 2) {
                                location = parts[0];
                                date = parts[1];
                            }
                        }
                    }

                    // Додаємо оголошення до списку
                    OLXAd adObject = new OLXAd(title, price, link, location, date);
                    ads.add(adObject);

                    // Виводимо в консоль для діагностики
                    System.out.println("Назва: " + title);
                    System.out.println("Ціна: " + price);
                    System.out.println("Посилання: " + link);
                    System.out.println();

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
        
        return ads;
    }
}