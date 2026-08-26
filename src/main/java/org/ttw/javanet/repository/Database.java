/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {
    private static final String URL = "jdbc:sqlite:./digital-observatory.db";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}
