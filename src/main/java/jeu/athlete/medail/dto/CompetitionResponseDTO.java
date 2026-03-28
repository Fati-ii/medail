package jeu.athlete.medail.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CompetitionResponseDTO {
    private Long id;
    private String nom;
    private String discipline;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;
}
