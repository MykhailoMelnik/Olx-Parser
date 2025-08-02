package org.example;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;
import java.util.ArrayList;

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
} 