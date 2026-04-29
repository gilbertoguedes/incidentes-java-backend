package com.promad.incidentes.service;

import com.promad.incidentes.dto.IncidenteDTO;
import com.promad.incidentes.dto.PrefolioDTO;
import com.promad.incidentes.form.FormConsultaIncidente;
import com.promad.incidentes.form.FormNota;
import com.promad.incidentes.form.FormPrefolio;
import reactor.core.publisher.Mono;

public interface IncidenteService {

    /**
     * Returns the incident matching the UUID + organisation ID.
     * Returns an empty Mono if not found.
     */
    Mono<IncidenteDTO> consultarIncidente(FormConsultaIncidente form);

    /**
     * Generates a pre-folio (pre-registration reference) for a new incident.
     */
    Mono<PrefolioDTO> generarPrefolio(FormPrefolio form);

    /**
     * Adds a note to an existing incident and returns the updated incident.
     * To be implemented by the candidate.
     */
    Mono<IncidenteDTO> agregarNota(FormNota form);
}
