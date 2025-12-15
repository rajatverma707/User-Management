package com.rv.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
public class DashboardController {

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/quote")
    public String getRandomQuote(){

            String url = "https://zenquotes.io/api/random";

            List<Map<String, Object>> response =
                    restTemplate.getForObject(url, List.class);

            if (response == null || response.isEmpty()) {
                return "No quote available";
            }

            Map<String, Object> quote = response.get(0);

            return quote.get("q") + " — " + quote.get("a");
        }
        }

