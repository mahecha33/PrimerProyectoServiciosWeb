package org.ciaf;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class PostExample {

    public static void sendPostRequest() {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            // Cuerpo JSON para crear un nuevo post
            String jsonInput = "{\"title\": \"Hola mundo\", \"body\": \"Este es un nuevo post\", \"userId\": 1}";

            // Enviar el cuerpo de la solicitud
            try (OutputStream os = connection.getOutputStream()) {
                os.write(jsonInput.getBytes());
                os.flush();
            }

            int status = connection.getResponseCode();
            System.out.println("POST - Código de respuesta: " + status);
            // Leer y mostrar la respuesta del servidor línea por línea
            Scanner scanner = new Scanner(connection.getInputStream());
            while (scanner.hasNext()) {
                System.out.println(scanner.nextLine());
            }
            scanner.close();
            connection.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
