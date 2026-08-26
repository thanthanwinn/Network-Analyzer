/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.service;

import java.util.List;
import org.ttw.javanet.collector.WifiCollector;
import org.ttw.javanet.observation.WifiObservation;
import org.ttw.javanet.repository.WifiObservationRepository;

public class ObservationService {
    private final WifiCollector collector;
    private final WifiObservationRepository repository;

    public ObservationService(WifiCollector collector, WifiObservationRepository repository) {
        this.collector = collector;
        this.repository = repository;
    }

    public void collect() throws Exception {
        List<WifiObservation> observations = this.collector.scan();
        for (WifiObservation observation : observations) {
            this.repository.save(observation);
        }
        System.out.println("Saved " + observations.size() + " observations.");
    }
}
