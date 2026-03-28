package jeu.athlete.medail.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import java.time.LocalDate;

@Data
public class CompetitionRequestDTO {
    @NotBlank(message = "Le nom est obligatoire")
    private String nom;
    
    private String discipline;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String statut;
}
