package org.ciaf;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Ejemplo de métodos HTTP con JSONPlaceholder ===");

        GetExample.sendGetRequest();
        System.out.println("-------------------------------");

        PostExample.sendPostRequest();
        System.out.println("-------------------------------");

        PutExample.sendPutRequest();
        System.out.println("-------------------------------");

        DeleteExample.sendDeleteRequest();
        System.out.println("-------------------------------");

        System.out.println("=== Fin de las peticiones ===");
    }
}
