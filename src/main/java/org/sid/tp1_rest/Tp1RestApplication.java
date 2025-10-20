package org.sid.tp1_rest;

import org.sid.tp1_rest.Enum.Genre;
import org.sid.tp1_rest.model.Etudiant;
import org.sid.tp1_rest.repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Tp1RestApplication implements CommandLineRunner {
    @Autowired
    EtudiantRepository etudiantRepository;


    public static void main(String[] args) {
        SpringApplication.run(Tp1RestApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        Etudiant et1 = Etudiant.builder().nom("badr").prenom("blf").genre(Genre.Homme)
                .build();
        etudiantRepository.save(et1);
        Etudiant et2 = Etudiant.builder().nom("tanji").prenom("dba3").genre(Genre.Femme)
                .build();
        etudiantRepository.save(et2);
        Etudiant et3 = Etudiant.builder().nom("zrika").prenom("imade").genre(Genre.Femme)
                .build();
        etudiantRepository.save(et3);
    }
}
