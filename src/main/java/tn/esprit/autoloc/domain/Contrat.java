package tn.esprit.autoloc.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Contrat {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;

    @OneToOne(optional = false)
    @JoinColumn(name = "reservation_id", unique = true)
    private Reservation reservation;
    @Setter(AccessLevel.NONE)
    @OneToMany(mappedBy = "contrat", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Paiement> paiements = new HashSet<>();

    public Contrat() {}

    public void addPaiement(Paiement p) { paiements.add(p); p.setContrat(this); }
    public void removePaiement(Paiement p) { paiements.remove(p); p.setContrat(null); }

    public void setPaiements(Set<Paiement> paiements) {
        this.paiements.clear();
        if (paiements != null) {
            for (Paiement paiement : paiements) {
                addPaiement(paiement);
            }
        }
    }
    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
        if (reservation != null) reservation.setContrat(this);
    }
}
