package br.edu.ifpb.bd.biblioteca.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {

  
    private static final String URL = "jdbc:postgresql://localhost:5432/biblioteca";
    private static final String USER = "postgres";
    private static final String PASS = "230906";

    public static Connection getConnection() throws Exception {
        Class.forName("org.postgresql.Driver");
        return DriverManager.getConnection(URL, USER, PASS);
    }

}
