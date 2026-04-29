package com.promad.incidentes.repository;

import com.promad.incidentes.dto.IncidenteDTO;
import com.promad.incidentes.dto.NotaDTO;
import com.promad.incidentes.dto.PrefolioDTO;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * In-memory mock repository — replaces Oracle ORDS for the exercise.
 * No database setup required.
 */
@Repository
public class MockIncidenteRepository {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    private final List<IncidenteDTO> incidentes = new ArrayList<>();
    private final AtomicInteger notaIdSeq = new AtomicInteger(100);
    private final AtomicInteger prefolioSeq = new AtomicInteger(1);

    public MockIncidenteRepository() {
        seedData();
    }

    // ─── Query ─────────────────────────────────────────────────────────────────

    public IncidenteDTO findByUuidAndOrg(String uuid, String idOrganizacion) {
        return incidentes.stream()
                .filter(i -> i.getUuid().equals(uuid)
                        && i.getIdOrganizacion().equals(idOrganizacion))
                .findFirst()
                .orElse(null);
    }

    // ─── Prefolio ──────────────────────────────────────────────────────────────

    /**
     * Creates a pre-folio (incident reference number before formal registration).
     *
     * @param uuid       business-unit UUID
     * @param idOrigen   origin type (1=phone, 2=app, 3=radio, ...)
     * @param creadoPor  operator ID who opened the call
     */
    public PrefolioDTO createPrefolio(String uuid, Integer idOrigen, String creadoPor) {
        String folio = String.format("PRE-%s-%04d", uuid.toUpperCase(), prefolioSeq.getAndIncrement());
        return PrefolioDTO.builder()
                .prefolio(folio)
                .uuid(uuid)
                .idOrigen(idOrigen)
                .creadoPor(creadoPor)
                .fechaCreacion(LocalDateTime.now().format(FORMATTER))
                .build();
    }

    // ─── Notes ────────────────────────────────────────────────────────────────

    /**
     * Adds a note to an existing incident and returns the updated incident.
     * Returns null if the incident is not found.
     */
    public IncidenteDTO addNota(String uuid, String idOrganizacion, String texto, String creadoPor) {
        IncidenteDTO incidente = findByUuidAndOrg(uuid, idOrganizacion);
        if (incidente == null) return null;

        NotaDTO nota = NotaDTO.builder()
                .id(notaIdSeq.getAndIncrement())
                .texto(texto)
                .creadoPor(creadoPor)
                .fechaCreacion(LocalDateTime.now().format(FORMATTER))
                .build();

        incidente.getNotas().add(nota);
        return incidente;
    }

    // ─── Seed data ─────────────────────────────────────────────────────────────

    private void seedData() {
        incidentes.add(IncidenteDTO.builder()
                .id(1)
                .uuid("org-001")
                .folio("CAD-2026-001")
                .motivo("Accidente vial")
                .estado("ACTIVO")
                .prioridad("ALTA")
                .direccion("Av. Insurgentes Sur 1234, CDMX")
                .creadoPor("operador01")
                .fechaCreacion("2026-04-22T09:15:00")
                .idOrganizacion("ORG-CDMX")
                .notas(new ArrayList<>())
                .build());

        incidentes.add(IncidenteDTO.builder()
                .id(2)
                .uuid("org-001")
                .folio("CAD-2026-002")
                .motivo("Robo a transeúnte")
                .estado("EN_ATENCION")
                .prioridad("MEDIA")
                .direccion("Calle Reforma 45, CDMX")
                .creadoPor("operador02")
                .fechaCreacion("2026-04-22T10:30:00")
                .idOrganizacion("ORG-CDMX")
                .notas(new ArrayList<>())
                .build());

        incidentes.add(IncidenteDTO.builder()
                .id(3)
                .uuid("org-002")
                .folio("CAD-2026-050")
                .motivo("Incendio estructural")
                .estado("ACTIVO")
                .prioridad("CRITICA")
                .direccion("Blvd. Puerta de Hierro 45, Guadalajara")
                .creadoPor("operador05")
                .fechaCreacion("2026-04-22T11:00:00")
                .idOrganizacion("ORG-GDL")
                .notas(new ArrayList<>())
                .build());
    }
}
