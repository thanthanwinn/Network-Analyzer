/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.parser;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import org.ttw.javanet.observation.WifiObservation;

public class WifiParser {
    public WifiObservation parse(String line) {
        List<String> fields = this.splitFields(line);
        String ssid = fields.get(0);
        String bssid = fields.get(1).replace("\\:", ":");
        int channel = Integer.parseInt(fields.get(2));
        int signal = Integer.parseInt(fields.get(3));
        String security = fields.get(4);
        return new WifiObservation(ssid, bssid, channel, signal, security, LocalDateTime.now());
    }

    private List<String> splitFields(String line) {
        ArrayList<String> fields = new ArrayList<String>();
        StringBuilder current = new StringBuilder();
        boolean escaped = false;
        char[] cArray = line.toCharArray();
        int n = cArray.length;
        int n2 = 0;
        while (n2 < n) {
            char c = cArray[n2];
            if (escaped) {
                current.append(c);
                escaped = false;
            } else if (c == '\\') {
                escaped = true;
                current.append(c);
            } else if (c == ':') {
                fields.add(current.toString());
                current.setLength(0);
            } else {
                current.append(c);
            }
            ++n2;
        }
        fields.add(current.toString());
        return fields;
    }
}
