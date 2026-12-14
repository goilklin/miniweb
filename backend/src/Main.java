package minimweb.backend.src;

public class Main {

    public static void main(String[] args) {

        try {

            HttpServerManager.start();

        } catch (Exception e) {

            System.out.println("Impossible de démarrer le serveur HTTP :");
            e.printStackTrace();

        }
    }
}