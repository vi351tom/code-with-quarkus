package org.acme;

import io.quarkus.qute.Template;
import io.quarkus.qute.TemplateInstance;
import io.quarkus.security.Authenticated;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.acme.model.Patient;
import java.util.List;

@Path("/patients")
@Authenticated
public class PatientsPage {

    private final Template patients;

    @Inject
    public PatientsPage(Template patients) {
        this.patients = patients;
    }

    @GET
    @Produces(MediaType.TEXT_HTML)
    public TemplateInstance page() {
        List<Patient> list = Patient.listAll();
        return patients.data("patients", list);
    }
}
