package entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import org.hibernate.Hibernate;
import org.hibernate.annotations.ColumnDefault;

import java.time.LocalTime;
import java.util.Objects;

@Embeddable
public class PolohaId implements java.io.Serializable {
    private static final long serialVersionUID = -2878342598938317438L;
    @Column(name = "id_let", nullable = false)
    private Integer idLet;

    @ColumnDefault("CURRENT_TIME")
    @Column(name = "cas", nullable = false)
    private LocalTime cas;

    public Integer getIdLet() {
        return idLet;
    }

    public void setIdLet(Integer idLet) {
        this.idLet = idLet;
    }

    public LocalTime getCas() {
        return cas;
    }

    public void setCas(LocalTime cas) {
        this.cas = cas;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        PolohaId entity = (PolohaId) o;
        return Objects.equals(this.cas, entity.cas) &&
                Objects.equals(this.idLet, entity.idLet);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cas, idLet);
    }

}