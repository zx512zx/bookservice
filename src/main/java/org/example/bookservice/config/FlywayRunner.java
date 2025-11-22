package org.example.bookservice.config;

import jakarta.annotation.PostConstruct;
import javax.sql.DataSource;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.SQLException;

@Component
public class FlywayRunner {

    @Autowired
    DataSource ds;

    @PostConstruct
    public void checkDb() throws SQLException {
        try (Connection conn = ds.getConnection()) {
            System.out.println(conn.getMetaData().getDatabaseProductName());
            System.out.println(conn.getMetaData().getDatabaseProductVersion());
        }
    }

}
