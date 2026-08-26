/*
 * Decompiled with CFR 0.152.
 */
package org.ttw.javanet.scheduler;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.ttw.javanet.service.ObservationService;

public class ObservationScheduler {
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final ObservationService observationService;

    public ObservationScheduler(ObservationService observationService) {
        this.observationService = observationService;
    }

    public void start() {
        this.scheduler.scheduleAtFixedRate(this::collect, 0L, 10L, TimeUnit.SECONDS);
    }

    private void collect() {
        try {
            this.observationService.collect();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
