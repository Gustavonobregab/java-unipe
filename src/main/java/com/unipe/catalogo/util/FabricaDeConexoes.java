package com.unipe.catalogo.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class FabricaDeConexoes {
    
    private static final String DB_HOST = System.getenv("DB_HOST") != null ? System.getenv("DB_HOST") : "localhost";
    private static final String DB_PORT = System.getenv("DB_PORT") != null ? System.getenv("DB_PORT") : "3306";
    private static final String DB_NAME = System.getenv("DB_NAME") != null ? System.getenv("DB_NAME") : "catalogo_midia";
    private static final String DB_USER = System.getenv("DB_USER") != null ? System.getenv("DB_USER") : "root";
    private static final String DB_PASSWORD = System.getenv("DB_PASSWORD") != null ? System.getenv("DB_PASSWORD") : "root";
    private static final String DB_TYPE = System.getenv("DB_TYPE") != null ? System.getenv("DB_TYPE") : "mysql";
    
    private static final String DRIVER_MYSQL = "com.mysql.cj.jdbc.Driver";
    private static final String DRIVER_POSTGRESQL = "org.postgresql.Driver";
    
    private static String getUrl() {
        if ("postgresql".equalsIgnoreCase(DB_TYPE)) {
            return "jdbc:postgresql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME;
        }
        return "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME + "?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
    }
    
    private static String getDriver() {
        if ("postgresql".equalsIgnoreCase(DB_TYPE)) {
            return DRIVER_POSTGRESQL;
        }
        return DRIVER_MYSQL;
    }
    
    static {
        try {
            Class.forName(getDriver());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Erro ao carregar driver do banco de dados", e);
        }
    }
    
    public static Connection obterConexao() throws SQLException {
        return DriverManager.getConnection(getUrl(), DB_USER, DB_PASSWORD);
    }
    
    public static boolean testarConexao() {
        try (Connection conexao = obterConexao()) {
            return conexao != null && !conexao.isClosed();
        } catch (SQLException e) {
            System.err.println("Erro ao testar conexão: " + e.getMessage());
            return false;
        }
    }
}

