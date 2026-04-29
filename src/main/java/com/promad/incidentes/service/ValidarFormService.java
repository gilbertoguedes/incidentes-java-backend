package com.promad.incidentes.service;

import com.google.gson.Gson;
import com.promad.incidentes.form.FormConsultaIncidente;
import com.promad.incidentes.form.FormNota;
import com.promad.incidentes.form.FormPrefolio;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Validates incoming request forms before they reach the service layer.
 * Returns null when the form is valid, or a Mono<String> containing
 * a JSON error body when it is not — matching the pattern used across
 * all CAD microservices.
 */
@Service
public class ValidarFormService {

    private final Gson gson = new Gson();

    // ──────────────────────────────────────────────────────────────────────────
    // validarConsultaIncidente
    // ──────────────────────────────────────────────────────────────────────────

    public Mono<String> validarConsultaIncidente(FormConsultaIncidente form) {
        List<String> errores = new ArrayList<>();

        if (form.getUuid() == null || form.getUuid().isBlank()) {
            errores.add("uuid no debe ser nulo o vacío");
        }

        return buildResponse(errores);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // validarPrefolio
    // ──────────────────────────────────────────────────────────────────────────

    public Mono<String> validarPrefolio(FormPrefolio form) {
        List<String> errores = new ArrayList<>();

        if (form.getUuid() == null || form.getUuid().isBlank()) {
            errores.add("uuid no debe ser nulo o vacío");
        }
        if (form.getIdOrigen() == null) {
            errores.add("idOrigen no debe ser nulo");
        }
        if (form.getCreadoPor() == null || form.getCreadoPor().isBlank()) {
            errores.add("creadoPor no debe ser nulo o vacío");
        }

        return buildResponse(errores);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // validarNota — TO BE IMPLEMENTED BY THE CANDIDATE
    // ──────────────────────────────────────────────────────────────────────────

    public Mono<String> validarNota(FormNota form) {
        List<String> errores = new ArrayList<>();

        if (form.getUuid() == null || form.getUuid().isBlank() ||
                form.getIdOrganizacion()  == null || form.getIdOrganizacion().isBlank() ||
                form.getCreadoPor() == null || form.getCreadoPor().isBlank()) {
            errores.add("Error en la validacion. Deben ser valores validos");
        }
        return buildResponse(errores);
    }

    // ──────────────────────────────────────────────────────────────────────────
    // Shared helper
    // ──────────────────────────────────────────────────────────────────────────

    private Mono<String> buildResponse(List<String> errores) {
        if (!errores.isEmpty()) {
            Map<String, List<String>> errorMap = new HashMap<>();
            errorMap.put("errores", errores);
            return Mono.just(gson.toJson(errorMap));
        }
        return null; // null == valid (same convention as real CAD microservices)
    }
}
