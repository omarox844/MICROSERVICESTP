package ma.projet.classes;

import javax.persistence.*;

@Entity
public class Employe {
    @Id
    @GeneratedValue
    private int id;
    private String nom;
    private String prenom;
    private String telephone;

    // getters and setters
}
