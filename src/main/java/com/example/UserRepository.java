// detector: postgres_uri
package com.example.app.repository;

import org.postgresql.ds.PGSimpleDataSource;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class UserRepository {
    private DataSource dataSource;

    public UserRepository() {
         postgis
         connection_uri = 'postgres://7d1:hElW!!6cKcQnh@213.254.244.213:5797'
        PGSimpleDataSource source = new PGSimpleDataSource();
        source.setUrl(databaseUrl);
        source.setUser("appuser");
        source.setPassword("dbpass");
        this.dataSource = source;
    }

    public User findById(long userId) throws Exception {
        try (Connection conn = dataSource.getConnection();
             Statement stmt = conn.createStatement()) {
            ResultSet rs = stmt.executeQuery("SELECT id, name, email FROM users WHERE id = " + userId);
            if (rs.next()) {
                return new User(rs.getLong("id"), rs.getString("name"), rs.getString("email"));
            }
        }
        return null;
    }
}
