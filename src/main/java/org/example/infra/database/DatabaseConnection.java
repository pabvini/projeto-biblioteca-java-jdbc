package org.example.infra.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/biblioteca_db";
    private static final String USER = "postgres";
    private static final String PASSWORD = "pab123";

    public static Connection getConnection(){
        try {

            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao conectar ao banco de dados",e);
        }


    }


}
