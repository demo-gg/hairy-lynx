package com.example.app.repository;

import org.postgresql.ds.PGPoolingDataSource;
import javax.sql.DataSource;

public class ConnectionPool {
    private static PGPoolingDataSource poolDataSource;

    static {
        poolDataSource = new PGPoolingDataSource();
        poolDataSource.setServerName("localhost");
        poolDataSource.setPortNumber(5432);
        poolDataSource.setDatabaseName("appdb");
        poolDataSource.setUser("appuser");
        poolDataSource.setPassword("apppass");
        poolDataSource.setMaxConnections(20);
        poolDataSource.setInitialConnections(5);
    }

    public static DataSource getDataSource() {
        return poolDataSource;
    }
}
