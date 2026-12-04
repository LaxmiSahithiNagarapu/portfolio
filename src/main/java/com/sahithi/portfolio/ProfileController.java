package com.sahithi.portfolio;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ProfileController {

    @GetMapping("/profile")
    public Map<String, Object> profile() {
        return Map.of(
            "name", "Laxmi Sahithi Nagarapu",
            "title", "Data Engineer",
            "location", "Dallas, TX",
            "focus", List.of("Azure Data Factory", "Databricks", "Spark", "Kafka", "Snowflake", "Java"),
            "email", "laxmisahithinagarapu@gmail.com"
        );
    }
}
