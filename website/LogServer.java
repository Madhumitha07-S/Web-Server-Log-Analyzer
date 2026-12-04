import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;

public class LogServer {

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(
            new InetSocketAddress(8080), 0
        );

        server.createContext("/", exchange -> {

            String path = exchange.getRequestURI().getPath();
            String ip = exchange.getRemoteAddress()
                                .getAddress().getHostAddress();

            int status = 200;
            String response;

            if (path.equals("/home")) {
                response = "Welcome to Home Page";
            } else if (path.equals("/products")) {
                response = "Welcome to Products Page";
            } else if (path.equals("/login")) {
                response = "Welcome to Login Page";
            } else {
                status = 404;
                response = "Page Not Found";
            }

            String log = ip + " " + LocalDateTime.now()
                + " GET " + path + " " + status
                + System.lineSeparator();

            Files.write(
                Paths.get("../logs/access.log"),
                log.getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

            exchange.sendResponseHeaders(status, response.length());

            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response.getBytes());
            }
        });

        server.start();

        System.out.println("Web Server started at http://localhost:8080");
    }
}
