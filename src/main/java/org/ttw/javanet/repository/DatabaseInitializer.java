 
package org.ttw.javanet.repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import org.ttw.javanet.repository.Database;

public class DatabaseInitializer {

    public static void initialize() {
        try (Connection connection = Database.connect();
             Statement statement = connection.createStatement()) {

            statement.execute("PRAGMA foreign_keys = ON");

            statement.execute(
                "CREATE TABLE IF NOT EXISTS wifi_network (" +
                "    id       INTEGER PRIMARY KEY AUTOINCREMENT," +
                "    bssid    TEXT NOT NULL UNIQUE," +
                "    ssid     TEXT," +
                "    security TEXT" +
                ")"
            );

            statement.execute(
                "CREATE TABLE IF NOT EXISTS wifi_observation (" +
                "    id               INTEGER PRIMARY KEY AUTOINCREMENT," +
                "    wifi_network_id  INTEGER NOT NULL," +
                "    channel          INTEGER," +
                "    signal           INTEGER," +
                "    observed_at      TEXT NOT NULL," +
                "    FOREIGN KEY (wifi_network_id) REFERENCES wifi_network(id)" +
                ")"
            );

            System.out.println("Database initialized.");

        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize database schema", e);
        }
    }
}