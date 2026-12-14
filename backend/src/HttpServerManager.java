package minimweb.backend.src;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HttpServerManager {

    public static void start() throws IOException {

        // Création du serveur HTTP sur le port 8080
        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8080),
            0
        );

        // Association de l'URL /api/reponse à notre gestionnaire
        server.createContext("/api/reponse", exchange -> {

            // Autoriser les requêtes provenant de notre frontend
            exchange.getResponseHeaders().set(
                "Access-Control-Allow-Origin",
                "http://localhost:8000"
            );

            // Vérifier la méthode HTTP utilisée
            if (!exchange.getRequestMethod().equals("GET")) {
                exchange.sendResponseHeaders(405, -1);
                exchange.close();
                return;
            }

            try {
                ReponseDAO dao = new ReponseDAO();
                String reponse = dao.getRandomResponse();

                if (reponse == null) {
                    reponse = "Aucune réponse disponible dans la base.";
                }

                // Construction de la réponse JSON
                String json = "{\"message\":\"" +
                    reponse.replace("\\", "\\\\")
                           .replace("\"", "\\\"")
                           .replace("\n", "\\n")
                           .replace("\r", "\\r") +
                    "\"}";

                byte[] responseBytes =
                    json.getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                    "Content-Type",
                    "application/json; charset=UTF-8"
                );

                exchange.sendResponseHeaders(
                    200,
                    responseBytes.length
                );

                try (OutputStream output = exchange.getResponseBody()) {
                    output.write(responseBytes);
                }

            } catch (Exception e) {

                e.printStackTrace();

                byte[] errorBytes =
                    "{\"error\":\"Erreur interne du serveur.\"}"
                    .getBytes(StandardCharsets.UTF_8);

                exchange.getResponseHeaders().set(
                    "Content-Type",
                    "application/json; charset=UTF-8"
                );

                exchange.sendResponseHeaders(
                    500,
                    errorBytes.length
                );

                try (OutputStream output = exchange.getResponseBody()) {
                    output.write(errorBytes);
                }
            }
        });

        // Démarrage du serveur
        server.start();

        System.out.println(
            "Serveur Java démarré sur http://localhost:8080"
        );
    }
}