package com.loan.genai;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RecommendationController {

    @PostMapping("/recommendations")
    public Map<String, Object> getRecommendations(@RequestBody Map<String, Object> input) {

        Map<String, Object> result = new HashMap<>();

        // Read input
        String tier = (String) input.getOrDefault("tier", "Gold");
        List<String> history = (List<String>) input.getOrDefault("history", Arrays.asList("Paris"));

        // Mock partner config
        int maxRecommendations = 3;
        List<String> exclude = Arrays.asList("Cruise Trip");

        // All options
        List<String> allOptions = Arrays.asList("Tokyo", "London", "Dubai", "Cruise Trip");

        List<String> finalList = new ArrayList<>();

        // Apply rules
        for (String option : allOptions) {
            if (!exclude.contains(option)) {
                finalList.add(option);
            }
            if (finalList.size() == maxRecommendations) {
                break;
            }
        }

        result.put("tier", tier);
        result.put("history", history);
        result.put("recommendations", finalList);

        return result;
    }
}