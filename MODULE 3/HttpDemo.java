import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpDemo {
    public static void main(String[] args) {
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("https://api.github.com"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );

            System.out.println("Status Code: " + response.statusCode());

            String body = response.body();

            // Extract one field manually
            if(body.contains("current_user_url")) {
                int start = body.indexOf("current_user_url");
                int end = body.indexOf(",", start);
                System.out.println("Extracted Data:");
                System.out.println(body.substring(start, end));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}