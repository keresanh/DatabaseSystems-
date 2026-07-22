package entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "osoby")
public class Osoby {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "osoby_id_gen")
    @SequenceGenerator(name = "osoby_id_gen", sequenceName = "osoby_id_osoby_seq", allocationSize = 1)
    @Column(name = "id_osoby", nullable = false)
    private Integer id;

    @Column(name = "cislo_pasu", length = 50)
    private String cisloPasu;

    @Column(name = "jmeno", nullable = false, length = 50)
    private String jmeno;

    @Column(name = "prijmeni", nullable = false, length = 50)
    private String prijmeni;

    @Column(name = "datum_narozeni", nullable = false)
    private LocalDate datumNarozeni;

    @Column(name = "telefonni_cislo", length = 20)
    private String telefonniCislo;

    @ManyToMany(mappedBy = "osoby")
    private Set<Let> lety = new HashSet<>();



    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "kontakt",
            joinColumns = @JoinColumn(name = "id_osoby"),
            inverseJoinColumns = @JoinColumn(name = "id_telefonni_cislo")
    )

    private Set<TelefonniCislo> telefonni_cisla = new HashSet<>();


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCisloPasu() {
        return cisloPasu;
    }

    public void setCisloPasu(String cisloPasu) {
        this.cisloPasu = cisloPasu;
    }

    public String getJmeno() {
        return jmeno;
    }

    public void setJmeno(String jmeno) {
        this.jmeno = jmeno;
    }

    public String getPrijmeni() {
        return prijmeni;
    }

    public void setPrijmeni(String prijmeni) {
        this.prijmeni = prijmeni;
    }

    public LocalDate getDatumNarozeni() {
        return datumNarozeni;
    }

    public void setDatumNarozeni(LocalDate datumNarozeni) {
        this.datumNarozeni = datumNarozeni;
    }

    public String getTelefonniCislo() {
        return telefonniCislo;
    }

    public void setTelefonniCislo(String telefonniCislo) {
        this.telefonniCislo = telefonniCislo;
    }
}