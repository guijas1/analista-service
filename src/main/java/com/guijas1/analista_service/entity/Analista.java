package com.guijas1.analista_service.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Analista {

    @Id
    private Long id;
    private String name;
    private String email;
    private String senha;
    private String localidade;

    @Enumerated
    private StatusAnalista status;
}
