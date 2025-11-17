package org.acme.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;

/**
 * Panache Entity zur Speicherung von Patientendaten in der Datenbank.
 * Erbt von PanacheEntity, um automatisch 'id' und CRUD-Methoden zu erhalten.
 */
@Entity
public class Patient extends PanacheEntity {
    // Vorname des Patienten
    public String vorname;
    // Nachname des Patienten
    public String nachname;

    // Standardkonstruktor (für Hibernate/JAXB erforderlich)
    public Patient() {}

    public Patient(String vorname, String nachname) {
        this.vorname = vorname;
        this.nachname = nachname;
    }
}