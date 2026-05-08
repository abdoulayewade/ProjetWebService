package sn.edu.isepat.tic.dbe.p6.gestion_pharmacie.Entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Pharmacie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    @Column(nullable = false)
    private String nom ;

    @Column(nullable = false)
    private String localite ;

    @Column(nullable = false)
    private String adresse ;

    @Column(nullable = false)
    private String tel;

    @Column(nullable = true)
    private String email;

}
