package org.ttw.javanet;

import org.pcap4j.core.*;
import org.pcap4j.packet.Packet;

public class PacketCollector {

    public void startCapture() throws PcapNativeException, NotOpenException {

        PcapNetworkInterface networkInterface =
                Pcaps.getDevByName("wlp0s20f3");

        if (networkInterface == null) {
            throw new IllegalStateException(
                    "Network interface not found"
            );
        }

        System.out.println(
                "Capturing from: " + networkInterface.getName()
        );

        PcapHandle handle = networkInterface.openLive(
                65536,
                PcapNetworkInterface.PromiscuousMode.PROMISCUOUS,
                10
        );

        while (true) {

            Packet packet = handle.getNextPacket();

            if (packet != null) {
                System.out.println(packet);
            }
        }
    }
}