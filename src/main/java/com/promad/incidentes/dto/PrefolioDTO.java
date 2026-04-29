package com.promad.incidentes.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrefolioDTO {
    private String prefolio;
    private String uuid;
    private Integer idOrigen;
    private String creadoPor;       // who created this pre-folio
    private String fechaCreacion;
}
