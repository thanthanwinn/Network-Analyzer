/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package org.ttw.javanet.observation;

import java.time.LocalDateTime;
import lombok.Generated;

public class WifiObservation {
    private String ssid;
    private String bssid;
    private int channel;
    private int signal;
    private String security;
    private LocalDateTime observedAt;

    @Generated
    public WifiObservation(String ssid, String bssid, int channel, int signal, String security, LocalDateTime observedAt) {
        this.ssid = ssid;
        this.bssid = bssid;
        this.channel = channel;
        this.signal = signal;
        this.security = security;
        this.observedAt = observedAt;
    }

    @Generated
    public String getSsid() {
        return this.ssid;
    }

    @Generated
    public String getBssid() {
        return this.bssid;
    }

    @Generated
    public int getChannel() {
        return this.channel;
    }

    @Generated
    public int getSignal() {
        return this.signal;
    }

    @Generated
    public String getSecurity() {
        return this.security;
    }

    @Generated
    public LocalDateTime getObservedAt() {
        return this.observedAt;
    }

    @Generated
    public void setSsid(String ssid) {
        this.ssid = ssid;
    }

    @Generated
    public void setBssid(String bssid) {
        this.bssid = bssid;
    }

    @Generated
    public void setChannel(int channel) {
        this.channel = channel;
    }

    @Generated
    public void setSignal(int signal) {
        this.signal = signal;
    }

    @Generated
    public void setSecurity(String security) {
        this.security = security;
    }

    @Generated
    public void setObservedAt(LocalDateTime observedAt) {
        this.observedAt = observedAt;
    }

    @Generated
    public String toString() {
        return "WifiObservation(ssid=" + this.getSsid() + ", bssid=" + this.getBssid() + ", channel=" + this.getChannel() + ", signal=" + this.getSignal() + ", security=" + this.getSecurity() + ", observedAt=" + String.valueOf(this.getObservedAt()) + ")";
    }
}
