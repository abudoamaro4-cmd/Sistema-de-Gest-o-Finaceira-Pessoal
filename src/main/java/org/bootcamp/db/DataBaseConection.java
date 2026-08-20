package org.bootcamp.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConection {
    private static final String URL = "jdbc:postgresql://localhost:5433/sistema_de_gestao_financeira";
    private static final String user = "postgres";
    private static final String PASSWORRD = "amaro0909";

    public static Connection databaseConnection() throws SQLException {

        return DriverManager.getConnection(URL,user,PASSWORRD);
    }
}
