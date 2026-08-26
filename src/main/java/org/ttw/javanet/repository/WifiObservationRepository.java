/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.ttw.javanet.observation.WifiObservation;
import org.ttw.javanet.repository.Database;

public class WifiObservationRepository {
    public void save(WifiObservation observation) throws SQLException {
        Throwable throwable = null;
        Object var3_4 = null;
        try (Connection connection = Database.connect();){
            long networkId = this.findNetworkId(connection, observation.getBssid());
            if (networkId == -1L) {
                networkId = this.insertNetwork(connection, observation);
            }
            this.insertObservation(connection, observation, networkId);
        }
        catch (Throwable throwable2) {
            if (throwable == null) {
                throwable = throwable2;
            } else if (throwable != throwable2) {
                throwable.addSuppressed(throwable2);
            }
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private long findNetworkId(Connection connection, String bssid) throws SQLException {
        String sql = "SELECT id\nFROM wifi_network\nWHERE bssid = ?\n";
        Throwable throwable = null;
        Object var5_6 = null;
        try (PreparedStatement statement = connection.prepareStatement(sql);){
            ResultSet resultSet;
            block14: {
                statement.setString(1, bssid);
                Throwable throwable2 = null;
                Object var8_11 = null;
                try {
                    long l;
                    resultSet = statement.executeQuery();
                    try {
                        if (!resultSet.next()) break block14;
                        l = resultSet.getLong("id");
                        if (resultSet == null) return l;
                    }
                    catch (Throwable throwable3) {
                        if (resultSet == null) throw throwable3;
                        resultSet.close();
                        throw throwable3;
                    }
                    resultSet.close();
                    return l;
                }
                catch (Throwable throwable4) {
                    if (throwable2 == null) {
                        throwable2 = throwable4;
                        throw throwable2;
                    }
                    if (throwable2 == throwable4) throw throwable2;
                    throwable2.addSuppressed(throwable4);
                    throw throwable2;
                }
            }
            if (resultSet == null) return -1L;
            resultSet.close();
            return -1L;
        }
        catch (Throwable throwable5) {
            if (throwable == null) {
                throwable = throwable5;
                throw throwable;
            }
            if (throwable == throwable5) throw throwable;
            throwable.addSuppressed(throwable5);
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private long insertNetwork(Connection connection, WifiObservation observation) throws SQLException {
        String sql = "INSERT INTO wifi_network\n(bssid, ssid, security)\nVALUES (?, ?, ?)\n";
        Throwable throwable = null;
        Object var5_6 = null;
        try (PreparedStatement statement = connection.prepareStatement(sql, 1);){
            ResultSet keys;
            block14: {
                statement.setString(1, observation.getBssid());
                statement.setString(2, observation.getSsid());
                statement.setString(3, observation.getSecurity());
                statement.executeUpdate();
                Throwable throwable2 = null;
                Object var8_11 = null;
                try {
                    long l;
                    keys = statement.getGeneratedKeys();
                    try {
                        if (!keys.next()) break block14;
                        l = keys.getLong(1);
                        if (keys == null) return l;
                    }
                    catch (Throwable throwable3) {
                        if (keys == null) throw throwable3;
                        keys.close();
                        throw throwable3;
                    }
                    keys.close();
                    return l;
                }
                catch (Throwable throwable4) {
                    if (throwable2 == null) {
                        throwable2 = throwable4;
                        throw throwable2;
                    }
                    if (throwable2 == throwable4) throw throwable2;
                    throwable2.addSuppressed(throwable4);
                    throw throwable2;
                }
            }
            if (keys == null) throw new SQLException("Could not create wifi network");
            keys.close();
            throw new SQLException("Could not create wifi network");
        }
        catch (Throwable throwable5) {
            if (throwable == null) {
                throwable = throwable5;
                throw throwable;
            }
            if (throwable == throwable5) throw throwable;
            throwable.addSuppressed(throwable5);
            throw throwable;
        }
    }

    private void insertObservation(Connection connection, WifiObservation observation, long networkId) throws SQLException {
        String sql = "INSERT INTO wifi_observation\n(wifi_network_id, channel, signal, observed_at)\nVALUES (?, ?, ?, ?)\n";
        Throwable throwable = null;
        Object var7_7 = null;
        try (PreparedStatement statement = connection.prepareStatement(sql);){
            statement.setLong(1, networkId);
            statement.setInt(2, observation.getChannel());
            statement.setInt(3, observation.getSignal());
            statement.setString(4, observation.getObservedAt().toString());
            statement.executeUpdate();
        }
        catch (Throwable throwable2) {
            if (throwable == null) {
                throwable = throwable2;
            } else if (throwable != throwable2) {
                throwable.addSuppressed(throwable2);
            }
            throw throwable;
        }
    }
}
