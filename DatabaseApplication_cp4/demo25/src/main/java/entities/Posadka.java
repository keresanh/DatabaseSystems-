package entities;

import jakarta.persistence.*;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "posadka")
public class Posadka extends Osoby{
    @ColumnDefault("true")
    @Column(name = "zdravotni_zpusobilost", nullable = false)
    private Boolean zdravotniZpusobilost = false;

    @Column(name = "pracovni_pozice", nullable = false, length = 50)
    private String pracovniPozice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_nadrizeny")
    private Posadka idNadrizeny;

    @OneToMany(mappedBy = "idNadrizeny")
    private Set<Posadka> podrizeni = new HashSet<>();


    public Boolean getZdravotniZpusobilost() {
        return zdravotniZpusobilost;
    }

    public void setZdravotniZpusobilost(Boolean zdravotniZpusobilost) {
        this.zdravotniZpusobilost = zdravotniZpusobilost;
    }

    public String getPracovniPozice() {
        return pracovniPozice;
    }

    public void setPracovniPozice(String pracovniPozice) {
        this.pracovniPozice = pracovniPozice;
    }

    public Posadka getIdNadrizeny() {
        return idNadrizeny;
    }

    public void setIdNadrizeny(Posadka idNadrizeny) {
        this.idNadrizeny = idNadrizeny;
    }

}