package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

@Controller
public class OLXController {

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @PostMapping("/parse")
    @ResponseBody
    public List<OLXAd> parseOLX(@RequestParam("baseUrl") String baseUrl,
                                 @RequestParam(value = "showTitle", required = false) boolean showTitle,
                                 @RequestParam(value = "showPrice", required = false) boolean showPrice,
                                 @RequestParam(value = "showLink", required = false) boolean showLink,
                                 @RequestParam(value = "showLocation", required = false) boolean showLocation,
                                 @RequestParam(value = "showDate", required = false) boolean showDate) {
        
        List<OLXAd> ads = new ArrayList<>();
        
        try {
            OLXParser parser = new OLXParser();
            ads = parser.parseAds(baseUrl, showTitle, showPrice, showLink, showLocation, showDate);
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        return ads;
    }
    
    @PostMapping("/export/txt")
    @ResponseBody
    public Map<String, String> exportAsTxt(@RequestParam("ads") String adsJson,
                                          @RequestParam(value = "showTitle", required = false) boolean showTitle,
                                          @RequestParam(value = "showPrice", required = false) boolean showPrice,
                                          @RequestParam(value = "showLink", required = false) boolean showLink,
                                          @RequestParam(value = "showLocation", required = false) boolean showLocation,
                                          @RequestParam(value = "showDate", required = false) boolean showDate) {
        
        Map<String, String> response = new HashMap<>();
        
        try {
            // Тут можна додати логіку для серверного експорту TXT
            // Поки що повертаємо підтвердження
            response.put("status", "success");
            response.put("message", "TXT експорт готовий для завантаження");
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Помилка експорту: " + e.getMessage());
        }
        
        return response;
    }
    
    @PostMapping("/export/csv")
    @ResponseBody
    public Map<String, String> exportAsCsv(@RequestParam("ads") String adsJson,
                                          @RequestParam(value = "showTitle", required = false) boolean showTitle,
                                          @RequestParam(value = "showPrice", required = false) boolean showPrice,
                                          @RequestParam(value = "showLink", required = false) boolean showLink,
                                          @RequestParam(value = "showLocation", required = false) boolean showLocation,
                                          @RequestParam(value = "showDate", required = false) boolean showDate) {
        
        Map<String, String> response = new HashMap<>();
        
        try {
            // Тут можна додати логіку для серверного експорту CSV
            response.put("status", "success");
            response.put("message", "CSV експорт готовий для завантаження");
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Помилка експорту: " + e.getMessage());
        }
        
        return response;
    }
    
    @PostMapping("/download/txt")
    public ResponseEntity<byte[]> downloadTxt(@RequestParam("ads") String adsJson,
                                           @RequestParam(value = "showTitle", required = false) boolean showTitle,
                                           @RequestParam(value = "showPrice", required = false) boolean showPrice,
                                           @RequestParam(value = "showLink", required = false) boolean showLink,
                                           @RequestParam(value = "showLocation", required = false) boolean showLocation,
                                           @RequestParam(value = "showDate", required = false) boolean showDate) {
        
        try {
            // Тут можна додати логіку для конвертації JSON в List<OLXAd>
            // Поки що повертаємо заглушку
            String content = "OLX оголошення\nДата експорту: " + java.time.LocalDateTime.now() + "\n\n";
            byte[] contentBytes = content.getBytes("UTF-8");
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.TEXT_PLAIN);
            headers.setContentDispositionFormData("attachment", "olx-ads.txt");
            
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(contentBytes);
                    
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
} 