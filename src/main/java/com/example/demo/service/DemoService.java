package com.example.demo.service;

import org.springframework.context.annotation.Configuration;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

@Configuration
public class DemoService {

    public void getDemoRecords() {

    }

    public List<String> getNames() {

        HttpClient httpClient = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://mycompany.internal.portal.com"))
                .header("pwd","sdfdsfas6+87434534#$%")
                .GET()
                .build();

        HttpResponse<String> response;
        try {
            response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

            ObjectMapper objectMapper = new ObjectMapper();

            List<String> result = objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<String>>() {
                    }
            );

            return result;

        } catch (Throwable e) {

        }

        System.out.println("Status: " + response.statusCode());
        System.out.println("Body: " + response.body());
    }
}
