package org.example.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationRequest {
    @NotNull(message = "L'ID du client est obligatoire")
    private Long clientId;
    
    @NotNull(message = "L'ID de la chambre est obligatoire")
    private Long chambreId;
    
    @NotNull(message = "La date de début est obligatoire")
    @FutureOrPresent(message = "La date de début doit être dans le futur")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateDebut;
    
    @NotNull(message = "La date de fin est obligatoire")
    @FutureOrPresent(message = "La date de fin doit être dans le futur")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dateFin;
    
    private String preferences;
}
