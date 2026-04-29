package com.promad.incidentes.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class IncidenteDTO {
    private Integer id;
    private String uuid;
    private String folio;
    private String motivo;
    private String estado;
    private String prioridad;
    private String direccion;
    private String creadoPor;
    private String fechaCreacion;
    private String idOrganizacion;
    private List<NotaDTO> notas;
}
