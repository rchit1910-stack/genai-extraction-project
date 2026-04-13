package com.loan.genai;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ExtractionController {

    @PostMapping("/extract")
    public Map<String, Object> extract(@RequestBody Map<String, Object> input) {

        Map<String, Object> result = new HashMap<>();

        int reportedIncome = (int) input.get("reportedIncome");

        // 🔐 PII MASKING
        String ssn = (String) input.getOrDefault("ssn", "123-45-6789");
        String maskedSSN = "XXX-XX-" + ssn.substring(ssn.length() - 4);

        int extractedIncome = 2000;

        result.put("employer", "ABC Corp");
        result.put("extractedIncome", extractedIncome);
        result.put("reportedIncome", reportedIncome);
        result.put("maskedSSN", maskedSSN);

        if (reportedIncome != extractedIncome) {
            result.put("flag", "Income mismatch detected");
        } else {
            result.put("flag", "No discrepancy");
        }

        return result;
    }
}