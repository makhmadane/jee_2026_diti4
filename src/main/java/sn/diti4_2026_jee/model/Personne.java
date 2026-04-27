package sn.diti4_2026_jee.model;

import lombok.*;

import javax.persistence.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private int id;

    @Column
    @NonNull
    private String nom;

    @Column
    @NonNull
    private String prenom;

    @Column
    @NonNull
    private int age;

    @ManyToOne
    @JoinColumn(name = "type_id")
    private Type type;
}
