package org.example.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ChambreRequest {
    @NotBlank(message = "Le type de chambre est obligatoire")
    private String type;
    
    @NotNull(message = "Le prix est obligatoire")
    @Min(value = 0, message = "Le prix doit être supérieur ou égal à 0")
    private Double prix;
    
    @NotNull(message = "La disponibilité est obligatoire")
    private Boolean disponible;
}
