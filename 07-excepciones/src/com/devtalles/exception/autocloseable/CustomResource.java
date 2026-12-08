package com.devtalles.exception.autocloseable;

public class CustomResource {
    static void main(String[] args) {
        try(
            FakeDataBaseConnection connection = new FakeDataBaseConnection();
        ) {
            connection.fetchData();
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
