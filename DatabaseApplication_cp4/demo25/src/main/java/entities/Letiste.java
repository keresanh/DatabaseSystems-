package entities;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "letiste")
public class Letiste {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "letiste_id_gen")
    @SequenceGenerator(name = "letiste_id_gen", sequenceName = "letiste_id_letiste_seq", allocationSize = 1)
    @Column(name = "id_letiste", nullable = false)
    private Integer id;

    @Column(name = "icao_kod", nullable = false, length = 10)
    private String icaoKod;

    @Column(name = "mesto", length = 100)
    private String mesto;

    @Column(name = "stat", nullable = false, length = 100)
    private String stat;

    @OneToMany(mappedBy ="idLetisteOdletu", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Let> odletoveLety = new HashSet<>();

    @OneToMany(mappedBy ="idLetistePriletu", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Let> priletoveLety = new HashSet<>();


    @OneToOne(mappedBy = "idLetiste", cascade = CascadeType.ALL, orphanRemoval = true)
    private RidiciVez ridiciVez;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getIcaoKod() {
        return icaoKod;
    }

    public void setIcaoKod(String icaoKod) {
        this.icaoKod = icaoKod;
    }

    public String getMesto() {
        return mesto;
    }

    public void setMesto(String mesto) {
        this.mesto = mesto;
    }

    public String getStat() {
        return stat;
    }

    public void setStat(String stat) {
        this.stat = stat;
    }

}