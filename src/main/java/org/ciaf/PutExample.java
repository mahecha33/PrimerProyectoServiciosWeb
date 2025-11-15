package org.ciaf;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class PutExample {

    public static void sendPutRequest() {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("PUT");
            // Permitir el envío de datos en el cuerpo de la solicitud
            connection.setDoOutput(true);
            connection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");

            // Cuerpo JSON para actualizar el post
            String jsonInput = "{\"id\": 1, \"title\": \"Post actualizado\", \"body\": \"Contenido nuevo del post\", \"userId\": 1}";
            // Enviar el cuerpo de la solicitud
            try (OutputStream os = connection.getOutputStream()) {
                os.write(jsonInput.getBytes());
                os.flush();
            }

            int status = connection.getResponseCode();
            System.out.println("PUT - Código de respuesta: " + status);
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
