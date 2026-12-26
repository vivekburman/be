package com.practice.taskapi.legacy;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Stage 5's "before Spring Data JPA" step: the three classes every
 * higher-level persistence API (JDBC templates, JPA, jOOQ, ...) is built on
 * top of -- {@link Connection}, {@link PreparedStatement}, {@link ResultSet}
 * -- used directly, with no framework, no connection pool, no ORM.
 *
 * <p>This is a standalone {@code main}, not part of the Spring Boot app or
 * its tests. Run it after {@code docker compose up -d} and at least one
 * Flyway migration has created the {@code tasks} table (starting the main
 * app once is the easiest way to get that):
 * <pre>
 *   java -cp target/classes com.practice.taskapi.legacy.JdbcRawDemo
 * </pre>
 */
public class JdbcRawDemo {
    private static final String URL = "jdbc:postgresql://localhost:5545/java_production";
    private static final String USER = "practice";
    private static final String PASSWORD = "practice";

    public static void main(String[] args) throws SQLException {
        // try-with-resources closes the Connection (and anything opened
        // from it) even if a query throws -- the same pattern Stage 3's
        // TransactionLog exercise covered for an AutoCloseable of our own.
        try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD)) {

            // A PreparedStatement sends the SQL text and the parameter
            // VALUES separately: the database parses "title = ?" once and
            // treats whatever string "?" is bound to purely as DATA, never
            // as SQL syntax. That's why it prevents SQL injection -- unlike
            // string-concatenating a value into the query text, e.g.
            //   "SELECT * FROM tasks WHERE title = '" + userInput + "'"
            // where a value like `' OR '1'='1` would change the query's
            // meaning. A PreparedStatement makes that kind of value just an
            // (unmatching) title to search for, nothing more.
            String title = "JDBC demo task";
            try (PreparedStatement insert = connection.prepareStatement(
                    "INSERT INTO tasks (title, done) VALUES (?, ?)")) {
                insert.setString(1, title);
                insert.setBoolean(2, false);
                int rowsInserted = insert.executeUpdate();
                System.out.println("Inserted " + rowsInserted + " row(s)");
            }

            try (PreparedStatement select = connection.prepareStatement(
                    "SELECT id, title, done FROM tasks WHERE title = ?")) {
                select.setString(1, title);
                try (ResultSet resultSet = select.executeQuery()) {
                    while (resultSet.next()) {
                        System.out.printf(
                                "id=%d title=%s done=%b%n",
                                resultSet.getLong("id"),
                                resultSet.getString("title"),
                                resultSet.getBoolean("done"));
                    }
                }
            }
        }
        // The connection above was opened and closed by hand -- exactly
        // the per-request cost HikariCP exists to avoid: opening a TCP
        // connection and authenticating is expensive enough that a real
        // app keeps a pool of already-open connections ready to hand out,
        // rather than paying that cost on every query. That's what
        // spring-boot-starter-data-jpa wires up automatically -- see
        // TaskRepository and application.properties.
    }
}
