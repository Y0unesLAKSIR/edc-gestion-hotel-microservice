package org.example.dto;

import lombok.Data;

@Data
public class ChambreResponse {
    private Long id;
    private String type;
    private Double prix;
    private boolean disponible;
}
