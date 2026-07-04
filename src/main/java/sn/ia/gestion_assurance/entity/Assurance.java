package sn.ia.gestion_assurance.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Assurance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    protected Long id;

    @NotBlank(message = "Le nom du client est obligatoire")
    @Size(min = 2, max = 50, message = "Le nom doit contenir entre 2 et 50 caractères")
    @Column(length = 50, name = "nom")
    protected String nomClient;

    @NotBlank(message = "Le numéro est obligatoire")
    @Pattern(regexp = "^[A-Z0-9\\-]+$", message = "Le numéro ne doit contenir que des lettres majuscules, chiffres et tirets")
    @Column
    protected String numero;

    @Positive(message = "Le montant doit être un nombre positif")
    @Column
    protected double montant;

    // Plusieurs Assurances appartiennent à un seul Type
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "type_id", nullable = false)
    @NotNull(message = "Le type d'assurance est obligatoire")
    protected Type type;
}
