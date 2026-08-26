/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.collector;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import org.ttw.javanet.observation.WifiObservation;
import org.ttw.javanet.parser.WifiParser;

public class WifiCollector {
    public List<WifiObservation> scan() throws IOException, InterruptedException {
        String line;
        WifiParser wifiParser = new WifiParser();
        ProcessBuilder processBuilder = new ProcessBuilder("nmcli", "-t", "-f", "SSID,BSSID,CHAN,SIGNAL,SECURITY", "device", "wifi", "list");
        Process process = processBuilder.start();
        ArrayList<WifiObservation> observations = new ArrayList<WifiObservation>();
        BufferedReader bufferReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        while ((line = bufferReader.readLine()) != null) {
            if (line.isBlank()) continue;
            WifiObservation observation = wifiParser.parse(line);
            observations.add(observation);
        }
        return observations;
    }
}
