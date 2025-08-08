package org.example;

import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class OLXExportUtil {
    
    /**
     * Експортує оголошення у форматі TXT
     */
    public static String exportToTxt(List<OLXAd> ads, boolean showTitle, boolean showPrice, 
                                   boolean showLink, boolean showLocation, boolean showDate) {
        StringBuilder sb = new StringBuilder();
        
        // Заголовок
        sb.append("📋 Оголошення з OLX\n");
        sb.append("Дата експорту: ").append(LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss"))).append("\n");
        sb.append("Кількість оголошень: ").append(ads.size()).append("\n\n");
        
        // Оголошення
        for (int i = 0; i < ads.size(); i++) {
            OLXAd ad = ads.get(i);
            sb.append(i + 1).append(". ");
            
            if (showTitle && ad.getTitle() != null && !ad.getTitle().isEmpty()) {
                sb.append("Назва: ").append(ad.getTitle()).append("\n");
            }
            if (showPrice && ad.getPrice() != null && !ad.getPrice().isEmpty()) {
                sb.append("Ціна: ").append(ad.getPrice()).append("\n");
            }
            if (showLink && ad.getLink() != null && !ad.getLink().isEmpty()) {
                sb.append("Посилання: ").append(ad.getLink()).append("\n");
            }
            if (showLocation && ad.getLocation() != null && !ad.getLocation().isEmpty()) {
                sb.append("Місце: ").append(ad.getLocation()).append("\n");
            }
            if (showDate && ad.getDate() != null && !ad.getDate().isEmpty()) {
                sb.append("Дата: ").append(ad.getDate()).append("\n");
            }
            sb.append("\n");
        }
        
        return sb.toString();
    }
    
    /**
     * Експортує оголошення у форматі CSV
     */
    public static String exportToCsv(List<OLXAd> ads, boolean showTitle, boolean showPrice, 
                                   boolean showLink, boolean showLocation, boolean showDate) {
        StringBuilder sb = new StringBuilder();
        
        // Заголовки CSV
        StringBuilder headers = new StringBuilder();
        if (showTitle) headers.append("Назва,");
        if (showPrice) headers.append("Ціна,");
        if (showLink) headers.append("Посилання,");
        if (showLocation) headers.append("Місце,");
        if (showDate) headers.append("Дата,");
        
        if (headers.length() > 0) {
            headers.setLength(headers.length() - 1); // Видаляємо останню кому
            sb.append(headers).append("\n");
        }
        
        // Дані
        for (OLXAd ad : ads) {
            StringBuilder row = new StringBuilder();
            
            if (showTitle) {
                row.append("\"").append(escapeCsvField(ad.getTitle())).append("\",");
            }
            if (showPrice) {
                row.append("\"").append(escapeCsvField(ad.getPrice())).append("\",");
            }
            if (showLink) {
                row.append("\"").append(escapeCsvField(ad.getLink())).append("\",");
            }
            if (showLocation) {
                row.append("\"").append(escapeCsvField(ad.getLocation())).append("\",");
            }
            if (showDate) {
                row.append("\"").append(escapeCsvField(ad.getDate())).append("\",");
            }
            
            if (row.length() > 0) {
                row.setLength(row.length() - 1); // Видаляємо останню кому
                sb.append(row).append("\n");
            }
        }
        
        return sb.toString();
    }
    
    /**
     * Експортує оголошення у форматі JSON
     */
    public static String exportToJson(List<OLXAd> ads) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("{\n");
        sb.append("  \"exportDate\": \"").append(LocalDateTime.now().toString()).append("\",\n");
        sb.append("  \"totalAds\": ").append(ads.size()).append(",\n");
        sb.append("  \"ads\": [\n");
        
        for (int i = 0; i < ads.size(); i++) {
            OLXAd ad = ads.get(i);
            sb.append("    {\n");
            sb.append("      \"title\": \"").append(escapeJsonField(ad.getTitle())).append("\",\n");
            sb.append("      \"price\": \"").append(escapeJsonField(ad.getPrice())).append("\",\n");
            sb.append("      \"link\": \"").append(escapeJsonField(ad.getLink())).append("\",\n");
            sb.append("      \"location\": \"").append(escapeJsonField(ad.getLocation())).append("\",\n");
            sb.append("      \"date\": \"").append(escapeJsonField(ad.getDate())).append("\"\n");
            sb.append("    }");
            
            if (i < ads.size() - 1) {
                sb.append(",");
            }
            sb.append("\n");
        }
        
        sb.append("  ]\n");
        sb.append("}");
        
        return sb.toString();
    }
    
    /**
     * Екранує поле для CSV
     */
    private static String escapeCsvField(String field) {
        if (field == null) return "";
        return field.replace("\"", "\"\"");
    }
    
    /**
     * Екранує поле для JSON
     */
    private static String escapeJsonField(String field) {
        if (field == null) return "";
        return field.replace("\\", "\\\\")
                   .replace("\"", "\\\"")
                   .replace("\n", "\\n")
                   .replace("\r", "\\r")
                   .replace("\t", "\\t");
    }
}
