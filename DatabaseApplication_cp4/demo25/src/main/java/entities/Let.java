package entities;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "let")
public class Let {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "let_id_gen")
    @SequenceGenerator(name = "let_id_gen", sequenceName = "let_id_let_seq", allocationSize = 1)
    @Column(name = "id_let", nullable = false)
    private Integer id;

    @Column(name = "palubni_cislo", nullable = false, length = 20)
    private String palubniCislo;

    @Column(name = "doba_odletu", nullable = false)
    private Instant dobaOdletu;

    @Column(name = "doba_priletu", nullable = false)
    private Instant dobaPriletu;


    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_letecka_linka", nullable = false)
    private LeteckaLinka leteckaLinka;


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "je_realizovan",
            joinColumns = @JoinColumn(name = "id_let"),
            inverseJoinColumns = @JoinColumn(name = "id_typ_letadla")
    )
    private Set<TypLetadla> typyLetadel = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "id_letiste_odletu",
            nullable = false)
    private Letiste idLetisteOdletu;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "id_letiste_priletu",
            nullable = false)
    private Letiste idLetistePriletu;


    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(
            name = "prepravuje",
            joinColumns = @JoinColumn(name = "id_let"),
            inverseJoinColumns = @JoinColumn(name = "id_osoby")
    )
    private Set<Osoby> osoby = new HashSet<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPalubniCislo() {
        return palubniCislo;
    }

    public void setPalubniCislo(String palubniCislo) {
        this.palubniCislo = palubniCislo;
    }

    public Instant getDobaOdletu() {
        return dobaOdletu;
    }

    public void setDobaOdletu(Instant dobaOdletu) {
        this.dobaOdletu = dobaOdletu;
    }

    public Instant getDobaPriletu() {
        return dobaPriletu;
    }

    public void setDobaPriletu(Instant dobaPriletu) {
        this.dobaPriletu = dobaPriletu;
    }

    public Set<Osoby> getOsoby() {
        return osoby;
    }

    public Set<TypLetadla> getTypyLetadel() {
        return typyLetadel;
    }
}