package org.sid.tp1_rest.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.sid.tp1_rest.Enum.Genre;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "students")
@Builder
public class Etudiant {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    @Column(name="nom_Et", nullable=false)
    private String nom;
    @Column(name="prenom_Et", nullable=false)
    private String prenom;
    @Enumerated(EnumType.STRING)
    private Genre genre;


}
