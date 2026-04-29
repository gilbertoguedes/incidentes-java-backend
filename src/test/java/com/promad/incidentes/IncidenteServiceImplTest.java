package com.promad.incidentes;

import com.promad.incidentes.dto.IncidenteDTO;
import com.promad.incidentes.dto.PrefolioDTO;
import com.promad.incidentes.form.FormConsultaIncidente;
import com.promad.incidentes.form.FormNota;
import com.promad.incidentes.form.FormPrefolio;
import com.promad.incidentes.repository.MockIncidenteRepository;
import com.promad.incidentes.service.IncidenteServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for IncidenteServiceImpl.
 *
 * These tests use the real MockIncidenteRepository (no mocking needed — it is
 * already in-memory). Use them as a reference for the tests you add.
 *
 * Run with:  ./gradlew test
 */
class IncidenteServiceImplTest {

    private IncidenteServiceImpl service;

    @BeforeEach
    void setUp() {
        MockIncidenteRepository repo = new MockIncidenteRepository();
        service = new IncidenteServiceImpl();
        // Inject the repository via reflection (avoids needing Spring context)
        try {
            var field = IncidenteServiceImpl.class.getDeclaredField("mockRepository");
            field.setAccessible(true);
            field.set(service, repo);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // ─── consultarIncidente ───────────────────────────────────────────────────

    @Test
    @DisplayName("consultarIncidente — devuelve incidente cuando uuid y org coinciden")
    void consultarIncidente_found() {
        FormConsultaIncidente form = new FormConsultaIncidente();
        form.setUuid("org-001");
        form.setIdOrganizacion("ORG-CDMX");

        // NOTE: this test currently FAILS because of Bug #2.
        // After fixing the bug, this test should pass.
        StepVerifier.create(service.consultarIncidente(form))
                .assertNext(incidente -> {
                    assertNotNull(incidente);
                    assertEquals("ORG-CDMX", incidente.getIdOrganizacion());
                    assertEquals("org-001", incidente.getUuid());
                })
                .verifyComplete();
    }

    @Test
    @DisplayName("consultarIncidente — devuelve Mono vacío cuando no se encuentra")
    void consultarIncidente_notFound() {
        FormConsultaIncidente form = new FormConsultaIncidente();
        form.setUuid("uuid-inexistente");
        form.setIdOrganizacion("ORG-CDMX");

        StepVerifier.create(service.consultarIncidente(form))
                .verifyComplete(); // empty Mono
    }

    // ─── generarPrefolio ─────────────────────────────────────────────────────

    @Test
    @DisplayName("generarPrefolio — devuelve prefolio con datos correctos")
    void generarPrefolio_success() {
        FormPrefolio form = new FormPrefolio();
        form.setUuid("org-001");
        form.setIdOrigen(1);
        form.setCreadoPor("operador03");

        StepVerifier.create(service.generarPrefolio(form))
                .assertNext(prefolio -> {
                    assertNotNull(prefolio.getPrefolio());
                    assertTrue(prefolio.getPrefolio().startsWith("PRE-ORG-001-"));
                    // NOTE: this assertion currently FAILS because of Bug #3.
                    // After fixing the bug, creadoPor should be "operador03".
                    assertEquals("operador03", prefolio.getCreadoPor());
                })
                .verifyComplete();
    }

    // ─── agregarNota — candidate must make this test pass ────────────────────

    @Test
    @DisplayName("agregarNota — agrega nota y devuelve incidente actualizado")
    void agregarNota_success() {
        FormNota form = new FormNota();
        form.setUuid("org-001");
        form.setIdOrganizacion("ORG-CDMX");
        form.setNota("Testigo confirmó placa ABC-123");
        form.setCreadoPor("operador01");

        // This test will throw UnsupportedOperationException until the candidate
        // implements agregarNota in IncidenteServiceImpl.
        StepVerifier.create(service.agregarNota(form))
                .assertNext(incidente -> {
                    assertNotNull(incidente);
                    assertFalse(incidente.getNotas().isEmpty());
                    assertEquals("Testigo confirmó placa ABC-123",
                            incidente.getNotas().get(0).getTexto());
                    assertEquals("operador01",
                            incidente.getNotas().get(0).getCreadoPor());
                })
                .verifyComplete();
    }
}
