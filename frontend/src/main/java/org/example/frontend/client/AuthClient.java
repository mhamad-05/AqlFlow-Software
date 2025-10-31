package org.example.frontend.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.frontend.model.UserModel;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class AuthClient {

    private static final String BASE_URL = "http://localhost:8081/api/auth";
    private static final HttpClient client = HttpClient.newHttpClient();

    // ✅ FIX: Add JavaTimeModule for LocalDateTime support
    private static final ObjectMapper mapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static UserModel login(String email, String password) {
        try {
            System.out.println(email + " " + password);
            String requestBody = String.format("{\"email\":\"%s\", \"password\":\"%s\"}", email, password);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/login"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                return mapper.readValue(response.body(), UserModel.class);
            } else {
                System.out.println("❌ Login failed: " + response.statusCode());
                System.out.println(response.body());
                return null;
            }

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean register(UserModel newUser) {
        try {
            System.out.println(newUser + "This is newUser");
            // ✅ Automatically serialize LocalDateTime correctly

            String jsonBody = mapper.writeValueAsString(newUser);
            System.out.println(jsonBody + "This is jsonBody");

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(BASE_URL + "/register"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("📤 Register Response Code: " + response.statusCode());
            System.out.println("📥 Response Body: " + response.body());

            return response.statusCode() == 200 || response.statusCode() == 201;

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
            return false;
        }
    }
}
