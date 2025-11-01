package org.example.frontend.client;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.example.frontend.model.Project;
import org.example.frontend.model.ProjectSummary;
import org.example.frontend.requests.ProjectRequest;
import org.example.frontend.util.SessionManager;

import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public final class ProjectsClient {

    private static final String BASE_URL = "http://localhost:8081/api/projects";
    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();
    private static final ObjectMapper MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    private ProjectsClient() {
    }

    public static List<Project> fetchProjects(String search, String status, String owner, String category, String sort) {
        try {
            String query = buildQuery(search, status, owner, category, sort);
            HttpRequest request = requestBuilder(BASE_URL + query).GET().build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            ensureSuccess(response);
            return Arrays.asList(MAPPER.readValue(response.body(), Project[].class));
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to fetch projects", e);
        }
    }

    public static ProjectSummary fetchSummary(String search, String status, String owner, String category) {
        try {
            String query = buildQuery(search, status, owner, category, null);
            HttpRequest request = requestBuilder(BASE_URL + "/summary" + query).GET().build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            ensureSuccess(response);
            return MAPPER.readValue(response.body(), ProjectSummary.class);
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to fetch project summary", e);
        }
    }

    public static Project fetchProject(long id) {
        try {
            HttpRequest request = requestBuilder(BASE_URL + "/" + id).GET().build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            ensureSuccess(response);
            return MAPPER.readValue(response.body(), Project.class);
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to load project", e);
        }
    }

    public static Project createProject(ProjectRequest payload) {
        try {
            String body = MAPPER.writeValueAsString(payload);
            HttpRequest request = requestBuilder(BASE_URL)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body))
                    .build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            ensureSuccess(response);
            return MAPPER.readValue(response.body(), Project.class);
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to create project", e);
        }
    }

    public static Project updateProject(long id, ProjectRequest payload) {
        try {
            String body = MAPPER.writeValueAsString(payload);
            HttpRequest request = requestBuilder(BASE_URL + "/" + id)
                    .header("Content-Type", "application/json")
                    .PUT(HttpRequest.BodyPublishers.ofString(body))
                    .build();
            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            ensureSuccess(response);
            return MAPPER.readValue(response.body(), Project.class);
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to update project", e);
        }
    }

    public static void deleteProject(long id) {
        try {
            HttpRequest request = requestBuilder(BASE_URL + "/" + id)
                    .DELETE()
                    .build();
            HttpResponse<Void> response = CLIENT.send(request, HttpResponse.BodyHandlers.discarding());
            if (response.statusCode() < 200 || response.statusCode() >= 300) {
                throw new IllegalStateException("Unable to delete project. Status: " + response.statusCode());
            }
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to delete project", e);
        }
    }

    public static byte[] downloadProjectPdf(long id) {
        try {
            HttpRequest request = requestBuilder(BASE_URL + "/" + id + "/export").GET().build();
            HttpResponse<byte[]> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofByteArray());
            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                return response.body();
            }
            throw new IllegalStateException("Unable to export project. Status: " + response.statusCode());
        } catch (IOException | InterruptedException e) {
            handleInterrupted(e);
            throw new IllegalStateException("Unable to export project", e);
        }
    }

    private static String buildQuery(String search, String status, String owner, String category, String sort) {
        StringBuilder builder = new StringBuilder();
        builder.append("?");
        if (search != null && !search.isBlank()) {
            appendQuery(builder, "search", search);
        }
        if (status != null && !status.isBlank()) {
            appendQuery(builder, "status", status);
        }
        if (owner != null && !owner.isBlank()) {
            appendQuery(builder, "owner", owner);
        }
        if (category != null && !category.isBlank()) {
            appendQuery(builder, "category", category);
        }
        if (sort != null && !sort.isBlank()) {
            appendQuery(builder, "sort", sort);
        }
        if (builder.length() == 1) {
            return "";
        }
        return builder.toString().replaceFirst("&", "");
    }

    private static void appendQuery(StringBuilder builder, String key, String value) {
        builder.append("&")
                .append(URLEncoder.encode(key, StandardCharsets.UTF_8))
                .append("=")
                .append(URLEncoder.encode(value, StandardCharsets.UTF_8));
    }

    private static HttpRequest.Builder requestBuilder(String url) {
        HttpRequest.Builder builder = HttpRequest.newBuilder(URI.create(url))
                .timeout(Duration.ofSeconds(10));
        String token = SessionManager.getAuthToken();
        if (token != null && !token.isBlank()) {
            builder.header("Authorization", "Bearer " + token);
        }
        return builder;
    }

    private static void ensureSuccess(HttpResponse<?> response) {
        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            return;
        }
        throw new IllegalStateException("Request failed with status " + response.statusCode());
    }

    private static void handleInterrupted(Exception e) {
        if (e instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
    }
}
