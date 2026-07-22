package entities;

import jakarta.persistence.*;

@Entity
@Table(name = "cestujici")
public class Cestujici extends Osoby {

    @Column(name = "cislo_sedadla", nullable = false, length = 10)
    private String cisloSedadla;

    public String getCisloSedadla() {
        return cisloSedadla;
    }

    public void setCisloSedadla(String cisloSedadla) {
        this.cisloSedadla = cisloSedadla;
    }

}