import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ParseVideoExample {
    private static final String API_URL =
            "https://api.xiazaitu.com/api/parseVideoUrl";

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: java ParseVideoExample \"https://v.douyin.com/...\"");
            System.exit(1);
        }

        String token = System.getenv("XIAZAITU_API_TOKEN");
        if (token == null || token.trim().isEmpty()) {
            System.err.println("Please set XIAZAITU_API_TOKEN.");
            System.exit(1);
        }

        HttpURLConnection connection = null;
        try {
            URL url = new URL(API_URL);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(30000);
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            connection.setRequestProperty("Accept", "application/json");

            String body = "{\"url\":\"" + escapeJson(args[0])
                    + "\",\"token\":\"" + escapeJson(token) + "\"}";

            try (OutputStream output = connection.getOutputStream()) {
                output.write(body.getBytes(StandardCharsets.UTF_8));
            }

            int statusCode = connection.getResponseCode();
            InputStream stream = statusCode >= 200 && statusCode < 400
                    ? connection.getInputStream() : connection.getErrorStream();

            if (stream != null) {
                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        System.out.println(line);
                    }
                }
            }

            System.err.println("HTTP status: " + statusCode);
        } catch (Exception e) {
            System.err.println("Request failed: " + e.getMessage());
            System.exit(1);
        } finally {
            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
