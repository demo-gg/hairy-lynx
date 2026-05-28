package com.example.app.config;

public class DatabaseConfig {
    private String host;
    private int port;
    private String database;
    private String username;
    private String password;

    public DatabaseConfig(String host, int port, String database, String username, String password) {
        this.host = host;
        this.port = port;
        this.database = database;
        this.username = username;
        this.password = password;
    }

    public String getJdbcUrl() {
        return String.format("jdbc:postgresql://%s:%d/%s", host, port, database);
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
