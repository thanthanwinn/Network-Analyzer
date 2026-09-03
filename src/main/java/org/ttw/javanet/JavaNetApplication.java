
package org.ttw.javanet;


import org.ttw.javanet.repository.*;
import org.ttw.javanet.collector.WifiCollector;
import org.ttw.javanet.repository.WifiObservationRepository;
import org.ttw.javanet.scheduler.ObservationScheduler;
import org.ttw.javanet.service.ObservationService;

public class JavaNetApplication {
    public static void main(String[] args) throws Exception {
        DatabaseInitializer.initialize();
        WifiCollector collector = new WifiCollector();
        WifiObservationRepository repository = new WifiObservationRepository();
        ObservationService service = new ObservationService(collector, repository);
        ObservationScheduler scheduler = new ObservationScheduler(service);
        scheduler.start();
        System.out.println("Digital Observatory started.");
        DataCollector dataCollector = new DataCollector();
        dataCollector.scanNetwork();
        
        PacketCollector collectors = new PacketCollector();

        collectors.startCapture();
    }
}
