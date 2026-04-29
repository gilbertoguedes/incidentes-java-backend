package com.promad.incidentes.form;

import lombok.Data;

/**
 * Form for adding a note to an existing incident.
 * Used by the POST /incidentes/notas endpoint (to be implemented by the candidate).
 */
@Data
public class FormNota {
    private String uuid;
    private String idOrganizacion;
    private String nota;
    private String creadoPor;

    public String getUuid() {
        return uuid;
    }

    public String getIdOrganizacion() {
        return idOrganizacion;
    }

    public String getNota() {
        return nota;
    }

    public String getCreadoPor() {
        return creadoPor;
    }
}
