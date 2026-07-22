package entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "telefonni_cislo")
public class TelefonniCislo {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "telefonni_cislo_id_gen")
    @SequenceGenerator(name = "telefonni_cislo_id_gen", sequenceName = "telefonni_cislo_id_telefonni_cislo_seq", allocationSize = 1)
    @Column(name = "id_telefonni_cislo", nullable = false)
    private Integer id;

    @Column(name = "telefonni_cislo", length = 20)
    private String telefonniCislo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTelefonniCislo() {
        return telefonniCislo;
    }

    public void setTelefonniCislo(String telefonniCislo) {
        this.telefonniCislo = telefonniCislo;
    }

    @ManyToMany(mappedBy = "telefonni_cisla")
    private Set<Osoby> osoby = new HashSet<>();

}