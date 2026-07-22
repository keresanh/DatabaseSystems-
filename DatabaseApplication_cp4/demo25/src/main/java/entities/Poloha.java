package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;

@Entity
@Table(name = "poloha")
public class Poloha {
    @SequenceGenerator(name = "poloha_id_gen", sequenceName = "letiste_id_letiste_seq", allocationSize = 1)
    @EmbeddedId
    private PolohaId id;

    @MapsId("idLet")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "id_let", nullable = false)
    private Let idLet;

    @Column(name = "esalon", nullable = false)
    private Integer esalon;

    @Column(name = "sirka", nullable = false, precision = 10, scale = 6)
    private BigDecimal sirka;

    @Column(name = "delka", nullable = false, precision = 10, scale = 6)
    private BigDecimal delka;

    @Column(name = "rychlost", nullable = false)
    private Integer rychlost;

    public PolohaId getId() {
        return id;
    }

    public void setId(PolohaId id) {
        this.id = id;
    }

    public Let getIdLet() {
        return idLet;
    }

    public void setIdLet(Let idLet) {
        this.idLet = idLet;
    }

    public Integer getEsalon() {
        return esalon;
    }

    public void setEsalon(Integer esalon) {
        this.esalon = esalon;
    }

    public BigDecimal getSirka() {
        return sirka;
    }

    public void setSirka(BigDecimal sirka) {
        this.sirka = sirka;
    }

    public BigDecimal getDelka() {
        return delka;
    }

    public void setDelka(BigDecimal delka) {
        this.delka = delka;
    }

    public Integer getRychlost() {
        return rychlost;
    }

    public void setRychlost(Integer rychlost) {
        this.rychlost = rychlost;
    }

}