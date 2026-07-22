package entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "letecka_linka")
public class LeteckaLinka {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "letecka_linka_id_gen")
    @SequenceGenerator(name = "letecka_linka_id_gen", sequenceName = "letecka_linka_id_letecka_linka_seq", allocationSize = 1)
    @Column(name = "id_letecka_linka", nullable = false)
    private Integer id;

    @Column(name = "nazev", nullable = false, length = 100)
    private String nazev;

    @Column(name = "stat", nullable = false, length = 100)
    private String stat;

    @Column(name = "iata_kod", nullable = false, length = 10)
    private String iataKod;

    @OneToMany(mappedBy = "leteckaLinka", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Let> lety = new HashSet<>();


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "vlastni",
            joinColumns = @JoinColumn(name = "id_letecka_linka"),
            inverseJoinColumns = @JoinColumn(name = "id_typ_letadla")
    )
    private Set<TypLetadla> typyLetadel = new HashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

    public String getIataKod() {
        return iataKod;
    }

    public void setIataKod(String iataKod) {
        this.iataKod = iataKod;
    }

}