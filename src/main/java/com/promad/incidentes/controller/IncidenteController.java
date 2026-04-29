package com.promad.incidentes.controller;

import com.promad.incidentes.dto.IncidenteDTO;
import com.promad.incidentes.dto.PrefolioDTO;
import com.promad.incidentes.form.FormConsultaIncidente;
import com.promad.incidentes.form.FormNota;
import com.promad.incidentes.form.FormPrefolio;
import com.promad.incidentes.service.IncidenteService;
import com.promad.incidentes.service.ValidarFormService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@Tag(name = "Incidentes", description = "Gestión de incidentes CAD")
@RestController
@RequestMapping("/incidentes")
@CrossOrigin(origins = "*")
public class IncidenteController {

    private static final Logger logger = LoggerFactory.getLogger(IncidenteController.class);

    @Autowired
    private IncidenteService incidenteService;

    @Autowired
    private ValidarFormService validarFormService;

    // ──────────────────────────────────────────────────────────────────────────
    // POST /incidentes/consultar
    // ──────────────────────────────────────────────────────────────────────────

    @Operation(summary = "Consulta un incidente por UUID y organización")
    @PostMapping("/consultar")
    public Mono<ResponseEntity<Object>> consultarIncidente(@RequestBody FormConsultaIncidente form) {
        logger.info("POST /incidentes/consultar - uuid={}", form.getUuid());

        Mono<String> validacion = validarFormService.validarConsultaIncidente(form);
        if (validacion != null) {
            return validacion.map(err -> ResponseEntity.badRequest().body((Object) err));
        }

        return incidenteService.consultarIncidente(form)
                .map(incidente -> ResponseEntity.ok().body((Object) incidente))
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Incidente no encontrado"));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // POST /incidentes/prefolio
    // ──────────────────────────────────────────────────────────────────────────

    @Operation(summary = "Genera un prefolio para un nuevo incidente")
    @PostMapping("/prefolio")
    public Mono<ResponseEntity<Object>> generarPrefolio(@RequestBody FormPrefolio form) {
        logger.info("POST /incidentes/prefolio - uuid={}, creadoPor={}", form.getUuid(), form.getCreadoPor());

        Mono<String> validacion = validarFormService.validarPrefolio(form);
        if (validacion != null) {
            return validacion.map(err -> ResponseEntity.badRequest().body((Object) err));
        }

        return incidenteService.generarPrefolio(form)
                .map(prefolio -> ResponseEntity.ok().body((Object) prefolio))
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body("No se pudo generar el prefolio"));
    }

    // ──────────────────────────────────────────────────────────────────────────
    // POST /incidentes/notas  — TO BE IMPLEMENTED BY THE CANDIDATE
    // ──────────────────────────────────────────────────────────────────────────

    @Operation(summary = "Agrega una nota a un incidente existente")
    @PostMapping("/notas")
    public Mono<ResponseEntity<Object>> agregarNota(@RequestBody FormNota form) {
        Mono<String> validacion = validarFormService.validarNota(form);
        if (validacion != null) {
            return validacion.map(err -> ResponseEntity.badRequest().body((Object) err));
        }

        return incidenteService.agregarNota(form)
                .map(incidente -> ResponseEntity.ok().body((Object)incidente))
                .defaultIfEmpty(ResponseEntity.status(HttpStatus.NOT_FOUND) //cambiado el codigo de respuesta http
                        .body("No se pudo agregar nota"));

    }
}
