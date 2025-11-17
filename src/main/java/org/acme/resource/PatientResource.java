package org.acme.resource;

import org.acme.model.Patient;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import jakarta.inject.Inject;
import org.eclipse.microprofile.jwt.JsonWebToken;
import java.util.Map;
import java.util.Collections;

/**
 * REST-Ressource für die Verwaltung von Patientendaten.
 * Pfad: /api/patients
 */
@Path("/api/patients")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PatientResource {
    
    @Inject
    JsonWebToken jwt;

    /**
     * Ruft alle Patienten ab.
     * GET /api/patients
     * @return Eine Liste aller Patienten.
     */
    @GET
    public List<Patient> listAll() {
        // Panache-Methode zur Auflistung aller Entitäten
        return Patient.listAll();
    }

    /**
     * Fügt einen neuen Patienten hinzu.
     * POST /api/patients
     * @param patient Das zu speichernde Patientenobjekt.
     * @return HTTP 201 Created mit dem gespeicherten Patienten.
     */
    @POST
    @Transactional
    public Response add(Patient patient) {
        // Panache-Methode zum Speichern der Entität in der Datenbank
        patient.persist();
        return Response.status(Response.Status.CREATED).entity(patient).build();
    }

    /**
     * Löscht einen Patienten anhand seiner ID.
     * DELETE /api/patients/{id}
     * @param id Die ID des zu löschenden Patienten.
     */
    @DELETE
    @Path("/{id}")
    @Transactional
    public void delete(@PathParam("id") Long id) {
        // Panache-Methode zum Löschen nach ID
        boolean deleted = Patient.deleteById(id);
        if (!deleted) {
             // Optional: Wirf eine Exception, wenn der Patient nicht gefunden wurde
             throw new NotFoundException("Patient mit ID " + id + " nicht gefunden.");
        }
    }
}