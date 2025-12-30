package org.example.dto;

import lombok.Data;

@Data
public class ClientResponse {
    private Long id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
}
