package com.example.demo;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class BajajApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(BajajApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        RestTemplate restTemplate = new RestTemplate();

        
        String generateUrl = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Saisridhar");  
        requestBody.put("regNo", "22bce8659"); 
        requestBody.put("email", "sai@gmail.com"); 

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, String>> request = new HttpEntity<>(requestBody, headers);

        ResponseEntity<Map> response = restTemplate.postForEntity(generateUrl, request, Map.class);

        String webhookUrl = (String) response.getBody().get("webhook");
        String accessToken = (String) response.getBody().get("accessToken");

        System.out.println("Webhook URL: " + webhookUrl);
        System.out.println("Access Token: " + accessToken);

        
        String finalSqlQuery = "SELECT * FROM students WHERE marks > 50;"; 

        
        // Step 3: Submit the SQL query
    String submitUrl = webhookUrl;  // ✅ use dynamic webhook URL from Step 1

    Map<String, String> sqlBody = new HashMap<>();
    sqlBody.put("finalQuery", finalSqlQuery);

    HttpHeaders sqlHeaders = new HttpHeaders();
    sqlHeaders.setContentType(MediaType.APPLICATION_JSON);
    sqlHeaders.setBearerAuth(accessToken); // JWT Authorization

    HttpEntity<Map<String, String>> sqlRequest = new HttpEntity<>(sqlBody, sqlHeaders);

    ResponseEntity<String> submitResponse =
        restTemplate.postForEntity(submitUrl, sqlRequest, String.class);

    System.out.println("✅ Submission Response: " + submitResponse.getBody());

    }
}

