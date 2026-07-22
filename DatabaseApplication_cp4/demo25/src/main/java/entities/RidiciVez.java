package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "ridici_vez")
public class RidiciVez {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "ridici_vez_id_gen")
    @SequenceGenerator(name = "ridici_vez_id_gen", sequenceName = "ridici_vez_id_ridici_vez_seq", allocationSize = 1)
    @Column(name = "id_ridici_vez", nullable = false)
    private Integer id;

    @Column(name = "umisteni", nullable = false, length = 64)
    private String umisteni;

    @Column(name = "nazev", length = 100)
    private String nazev;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_letiste", nullable = false, unique = true)
    private Letiste idLetiste;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUmisteni() {
        return umisteni;
    }

    public void setUmisteni(String umisteni) {
        this.umisteni = umisteni;
    }

    public String getNazev() {
        return nazev;
    }

    public void setNazev(String nazev) {
        this.nazev = nazev;
    }

    public Letiste getIdLetiste() {
        return idLetiste;
    }

    public void setIdLetiste(Letiste idLetiste) {
        this.idLetiste = idLetiste;
    }

}