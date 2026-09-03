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
    	
        try (Connection connection = Database.connect();){
            long networkId = this.findNetworkId(connection, observation.getBssid());
            if (networkId == -1L) {
                networkId = this.insertNetwork(connection, observation);
            }
            this.insertObservation(connection, observation, networkId);
        }catch (SQLException e) {
			throw new SQLException("Failed to save wifi observation", e);
		}
       
    }

   
    private long findNetworkId(Connection connection, String bssid) throws SQLException {
    	
        String sql = "SELECT id\nFROM wifi_network\nWHERE bssid = ?\n";
        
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
                }catch(Exception e) {
					throw new SQLException("Failed to find network ID for BSSID: " + bssid, e);
				}
            }
            resultSet.close();
            return -1L;
        }
        
    }


    private long insertNetwork(Connection connection, WifiObservation observation) throws SQLException {
        String sql = "INSERT INTO wifi_network\n(bssid, ssid, security)\nVALUES (?, ?, ?)\n";
        
        try (PreparedStatement statement = connection.prepareStatement(sql, 1);){
            ResultSet keys;
            block14: {
                statement.setString(1, observation.getBssid());
                statement.setString(2, observation.getSsid());
                statement.setString(3, observation.getSecurity());
                statement.executeUpdate();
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
                catch (SQLException e) {
                	throw new SQLException("Failed to insert wifi network", e);
                }
            }
            
            keys.close();
            throw new SQLException("Could not create wifi network");
        }catch (SQLException e) {
			throw new SQLException("Failed to insert wifi network", e);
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
        }catch (SQLException e) {
        	throw new SQLException("Failed to insert wifi observation", e);
        }
    }
}
