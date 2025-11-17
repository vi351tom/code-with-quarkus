package org.acme;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import io.quarkus.runtime.StartupEvent;
import org.acme.model.Patient;

@ApplicationScoped
public class StartupBean {

    void onStart(@Observes StartupEvent ev) {
        // Seed sample patients if DB empty (helpful for development)
        try {
            if (Patient.count() == 0) {
                Patient p1 = new Patient("Max", "Mustermann");
                p1.persist();
                Patient p2 = new Patient("Erika", "Musterfrau");
                p2.persist();
            }
        } catch (Exception e) {
            // ignore seeding errors in environments without DB configured
        }
    }
}
