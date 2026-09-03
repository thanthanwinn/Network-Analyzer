package org.ttw.javanet;

import java.io.IOException;
import java.net.InetAddress;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DataCollector {

    private final ExecutorService pool = Executors.newFixedThreadPool(50);

    public void checkHost(String ip) throws IOException {
        InetAddress address = InetAddress.getByName(ip);

        boolean reachable = address.isReachable(1000);

        System.out.println(ip + " reachable: " + reachable);
    }
    
    public void scanNetwork() {

        for (int i = 1; i <= 254; i++) {

            String ip = "192.168.1." + i;

            pool.submit(() -> scanHost(ip));
        }
    }
    

    private void scanHost(String ip) {

        try {
            InetAddress address = InetAddress.getByName(ip);

            if (address.isReachable(1000)) {

                String hostname = address.getHostName();
                
                String macAddress = getMacAddress(ip);

                System.out.println(
                        "Found: " + ip +
                        " | Hostname: " + hostname +
                        " | MAC: " + macAddress
                );
            }

        } catch (IOException e) {
            System.err.println(
                    "Failed to scan " + ip + ": " + e.getMessage()
            );
        }
    }
    
    
    private String getMacAddress(String ip) {

        try {
            Process process = new ProcessBuilder(
                    "ip", "neigh", "show", ip
            ).start();

            try (var reader = process.inputReader()) {

                String line = reader.readLine();

                if (line != null) {
                    String[] parts = line.split("\\s+");

                    for (int i = 0; i < parts.length - 1; i++) {

                        if (parts[i].equals("lladdr")) {
                            return parts[i + 1];
                        }
                    }
                }
            }

        } catch (IOException e) {
            System.err.println(
                    "Failed to get MAC for " + ip + ": " + e.getMessage()
            );
        }

        return null;
    }
}