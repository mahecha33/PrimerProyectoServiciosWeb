package org.ciaf;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class GetExample {

    public static void sendGetRequest() {
        try {
            URL url = new URL("https://jsonplaceholder.typicode.com/posts/1");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            int status = connection.getResponseCode();
            System.out.println("GET - Código de respuesta: " + status);

            // Leer la respuesta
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
