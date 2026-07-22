package entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "typ_letadla")
public class TypLetadla {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "typ_letadla_id_gen")
    @SequenceGenerator(name = "typ_letadla_id_gen", sequenceName = "typ_letadla_id_typ_letdla_seq", allocationSize = 1)
    @Column(name = "id_typ_letadla", nullable = false)
    private Integer id;

    @Column(name = "model", nullable = false, length = 50)
    private String model;

    @Column(name = "vyrobce", nullable = false, length = 100)
    private String vyrobce;

    @Column(name = "varianta", nullable = false, length = 50)
    private String varianta;

    @Column(name = "pocet_posadek")
    private Integer pocetPosadek;

    @Column(name = "kapacita_cestujicich")
    private Integer kapacitaCestujicich;

    @Column(name = "preferovana_vyska")
    private Integer preferovanaVyska;

    @ManyToMany(mappedBy = "typyLetadel")
    private Set<Let> lety = new HashSet<>();

    @ManyToMany(mappedBy = "typyLetadel")
    private Set<LeteckaLinka> leteckeLinky = new HashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getVyrobce() {
        return vyrobce;
    }

    public void setVyrobce(String vyrobce) {
        this.vyrobce = vyrobce;
    }

    public String getVarianta() {
        return varianta;
    }

    public void setVarianta(String varianta) {
        this.varianta = varianta;
    }

    public Integer getPocetPosadek() {
        return pocetPosadek;
    }

    public void setPocetPosadek(Integer pocetPosadek) {
        this.pocetPosadek = pocetPosadek;
    }

    public Integer getKapacitaCestujicich() {
        return kapacitaCestujicich;
    }

    public void setKapacitaCestujicich(Integer kapacitaCestujicich) {
        this.kapacitaCestujicich = kapacitaCestujicich;
    }

    public Integer getPreferovanaVyska() {
        return preferovanaVyska;
    }

    public void setPreferovanaVyska(Integer preferovanaVyska) {
        this.preferovanaVyska = preferovanaVyska;
    }

}